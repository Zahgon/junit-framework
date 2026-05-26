/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine.support.hierarchical;

import static java.util.Comparator.comparing;
import static java.util.Objects.requireNonNull;
import static java.util.concurrent.CompletableFuture.completedFuture;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.junit.platform.commons.util.ExceptionUtils.throwAsUncheckedException;
import static org.junit.platform.engine.support.hierarchical.ExclusiveResource.GLOBAL_READ_WRITE;
import static org.junit.platform.engine.support.hierarchical.Node.ExecutionMode.SAME_THREAD;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.Semaphore;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.util.ClassLoaderUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.hierarchical.ParallelHierarchicalTestExecutorServiceFactory.ParallelExecutorServiceType;

/**
 * An {@linkplain HierarchicalTestExecutorService executor service} based on a
 * regular thread pool that executes {@linkplain TestTask test tasks} with the
 * configured parallelism.
 *
 * @since 6.1
 * @see ParallelHierarchicalTestExecutorServiceFactory
 * @see ParallelExecutorServiceType#WORKER_THREAD_POOL
 * @see DefaultParallelExecutionConfigurationStrategy
 */
@API(status = EXPERIMENTAL, since = "6.1")
public final class WorkerThreadPoolHierarchicalTestExecutorService implements HierarchicalTestExecutorService {

    /*
		This implementation is based on a regular thread pool and a work queue shared among all worker threads.

		Each worker thread scans the shared work queue for tasks to run. Since the tasks represent hierarchically
		structured tests, container tasks will call `submit(TestTask)` or `invokeAll(List<TestTask>)` for their
		children, recursively.

		To maintain the desired parallelism -- regardless whether the user code performs any blocking operations --
		a fixed number of worker leases is configured. Whenever a task is submitted to the work queue to be executed
		concurrently, an attempt is made to acquire a worker lease. If a worker lease was acquired, a worker thread is
		started. Each worker thread attempts to "steal" queue entries for its children and execute them itself prior to
		waiting for its children to finish.

		To optimize CPU utilization, whenever a worker thread does need to block, it temporarily gives up its worker
		lease and attempts to start another worker thread to compensate for the reduced `parallelism`. If the max pool
	    size does not permit starting another thread, the attempt is ignored in case there are still other active worker
	    threads.

		The same happens in case a resource lock needs to be acquired.

		To minimize the number of idle workers, worker threads will prefer to steal top level tasks, while working
		through their own task hierarchy in a depth first fashion. Furthermore, child tasks with execution mode
		`CONCURRENT` are submitted to the shared queue prior to executing those with execution mode `SAME_THREAD`
		directly.
	*/
    private static final Logger logger = LoggerFactory.getLogger(WorkerThreadPoolHierarchicalTestExecutorService.class);

    private final WorkQueue workQueue = new WorkQueue();

    private final ExecutorService executor;

    private final int parallelism;

    private final WorkerLeaseManager workerLeaseManager;

    /**
     * Create a new {@code WorkerThreadPoolHierarchicalTestExecutorService}
     * based on the supplied {@link ParallelExecutionConfiguration}.
     *
     * <p>The following attributes of the supplied configuration are applied to
     * the thread pool used by this executor service:
     *
     * <ul>
     *     <li>{@link ParallelExecutionConfiguration#getParallelism()}</li>
     *     <li>{@link ParallelExecutionConfiguration#getCorePoolSize()}</li>
     *     <li>{@link ParallelExecutionConfiguration#getMaxPoolSize()}</li>
     *     <li>{@link ParallelExecutionConfiguration#getKeepAliveSeconds()}</li>
     * </ul>
     *
     * <p>The remaining attributes, such as
     * {@link ParallelExecutionConfiguration#getMinimumRunnable()} and
     * {@link ParallelExecutionConfiguration#getSaturatePredicate()}, are
     * ignored.
     *
     * @see ParallelHierarchicalTestExecutorServiceFactory#create(ConfigurationParameters)
     */
    WorkerThreadPoolHierarchicalTestExecutorService(ParallelExecutionConfiguration configuration) {
        this(configuration, ClassLoaderUtils.getDefaultClassLoader());
    }

    // package-private for testing
    WorkerThreadPoolHierarchicalTestExecutorService(ParallelExecutionConfiguration configuration, ClassLoader classLoader) {
        ThreadFactory threadFactory = new WorkerThreadFactory(classLoader);
        parallelism = configuration.getParallelism();
        workerLeaseManager = new WorkerLeaseManager(parallelism, this::maybeStartWorker);
        var rejectedExecutionHandler = new LeaseAwareRejectedExecutionHandler(workerLeaseManager);
        executor = new ThreadPoolExecutor(configuration.getCorePoolSize(), configuration.getMaxPoolSize(), configuration.getKeepAliveSeconds(), SECONDS, new SynchronousQueue<>(), threadFactory, rejectedExecutionHandler);
        logger.trace(() -> "initialized thread pool for parallelism of " + configuration.getParallelism());
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<@Nullable Void> submit(TestTask testTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     *
     * @implNote This method must be called from within a worker thread that
     * belongs to this executor.
     */
    @Override
    public void invokeAll(List<? extends TestTask> testTasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private WorkQueue.Entry enqueue(TestTask testTask, int index) {
        var entry = workQueue.add(testTask, index);
        maybeStartWorker();
        return entry;
    }

    private void forkAll(Collection<WorkQueue.Entry> entries) {
        if (entries.isEmpty()) {
            return;
        }
        workQueue.addAll(entries);
        // start at most (parallelism - 1) new workers as this method is called from a worker thread holding a lease
        for (int i = 0; i < Math.min(parallelism - 1, entries.size()); i++) {
            maybeStartWorker();
        }
    }

    private void maybeStartWorker() {
        maybeStartWorker(() -> false);
    }

    private void maybeStartWorker(BooleanSupplier doneCondition) {
        if (executor.isShutdown() || workQueue.isEmpty() || doneCondition.getAsBoolean()) {
            return;
        }
        var workerLease = workerLeaseManager.tryAcquire();
        if (workerLease == null) {
            return;
        }
        executor.execute(new RunLeaseAwareWorker(workerLease, doneCondition));
    }

    private record RunLeaseAwareWorker(WorkerLease workerLease, BooleanSupplier parentDoneCondition) implements Runnable {

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class WorkerThreadFactory implements ThreadFactory {

        private static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);

        private final AtomicInteger threadNumber = new AtomicInteger(1);

        private final int poolNumber;

        private final ClassLoader classLoader;

        WorkerThreadFactory(ClassLoader classLoader) {
            this.classLoader = classLoader;
            this.poolNumber = POOL_NUMBER.getAndIncrement();
        }

        @Override
        public Thread newThread(Runnable runnable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class WorkerThread extends Thread {

        private final Deque<State> stateStack = new ArrayDeque<>();

        @Nullable
        WorkerLease workerLease;

        WorkerThread(Runnable runnable, String name) {
            super(runnable, name);
        }

        @Nullable
        static WorkerThread get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static WorkerThread getOrThrow() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        WorkerThreadPoolHierarchicalTestExecutorService executor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void processQueueEntries(WorkerLease workerLease, BooleanSupplier doneCondition) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void processQueueEntries() {
            var entriesRequiringResourceLocks = new ArrayList<WorkQueue.Entry>();
            for (var entry : workQueue) {
                var result = tryToStealWork(entry, BlockingMode.NON_BLOCKING);
                if (result == WorkStealResult.EXECUTED_BY_THIS_WORKER) {
                    // After executing a test a significant amount of time has passed.
                    // Process the queue from the beginning
                    return;
                }
                if (result == WorkStealResult.RESOURCE_LOCK_UNAVAILABLE) {
                    entriesRequiringResourceLocks.add(entry);
                }
            }
            for (var entry : entriesRequiringResourceLocks) {
                var result = tryToStealWork(entry, BlockingMode.BLOCKING);
                if (result == WorkStealResult.EXECUTED_BY_THIS_WORKER) {
                    return;
                }
            }
        }

        <T> T runBlocking(BooleanSupplier doneCondition, BlockingAction<T> blockingAction) throws InterruptedException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void invokeAll(List<? extends TestTask> testTasks) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private List<WorkQueue.Entry> forkConcurrentChildren(List<? extends TestTask> children, Consumer<TestTask> isolatedTaskCollector, List<TestTask> sameThreadTasks) {
            List<WorkQueue.Entry> queueEntries = new ArrayList<>(children.size());
            for (TestTask child : children) {
                if (requiresGlobalReadWriteLock(child)) {
                    isolatedTaskCollector.accept(child);
                } else if (child.getExecutionMode() == SAME_THREAD) {
                    sameThreadTasks.add(child);
                } else {
                    queueEntries.add(new WorkQueue.Entry(child, nextChildIndex()));
                }
            }
            if (!queueEntries.isEmpty()) {
                queueEntries.sort(WorkQueue.Entry.CHILD_COMPARATOR);
                if (sameThreadTasks.isEmpty()) {
                    // hold back one task for this thread
                    var firstEntry = queueEntries.remove(0);
                    sameThreadTasks.add(firstEntry.task);
                }
                forkAll(queueEntries);
            }
            return queueEntries;
        }

        private Map<WorkStealResult, List<WorkQueue.Entry>> tryToStealWorkWithoutBlocking(Iterable<WorkQueue.Entry> queueEntries) {
            Map<WorkStealResult, List<WorkQueue.Entry>> queueEntriesByResult = new EnumMap<>(WorkStealResult.class);
            tryToStealWork(queueEntries, BlockingMode.NON_BLOCKING, queueEntriesByResult);
            return queueEntriesByResult;
        }

        private void tryToStealWorkWithBlocking(Map<WorkStealResult, List<WorkQueue.Entry>> queueEntriesByResult) {
            var entriesRequiringResourceLocks = queueEntriesByResult.remove(WorkStealResult.RESOURCE_LOCK_UNAVAILABLE);
            if (entriesRequiringResourceLocks == null) {
                return;
            }
            tryToStealWork(entriesRequiringResourceLocks, BlockingMode.BLOCKING, queueEntriesByResult);
        }

        private void tryToStealWork(Iterable<WorkQueue.Entry> entries, BlockingMode blocking, Map<WorkStealResult, List<WorkQueue.Entry>> queueEntriesByResult) {
            for (var entry : entries) {
                var result = tryToStealWork(entry, blocking);
                queueEntriesByResult.computeIfAbsent(result, __ -> new ArrayList<>()).add(entry);
            }
        }

        private WorkStealResult tryToStealWork(WorkQueue.Entry entry, BlockingMode blockingMode) {
            if (entry.future.isDone()) {
                return WorkStealResult.EXECUTED_BY_DIFFERENT_WORKER;
            }
            var claimed = workQueue.remove(entry);
            if (claimed) {
                logger.trace(() -> "stole work: " + entry.task);
                var executed = executeStolenWork(entry, blockingMode);
                if (executed) {
                    return WorkStealResult.EXECUTED_BY_THIS_WORKER;
                }
                workQueue.reAdd(entry);
                return WorkStealResult.RESOURCE_LOCK_UNAVAILABLE;
            }
            return WorkStealResult.EXECUTED_BY_DIFFERENT_WORKER;
        }

        private void waitFor(Map<WorkStealResult, List<WorkQueue.Entry>> queueEntriesByResult) {
            var children = queueEntriesByResult.get(WorkStealResult.EXECUTED_BY_DIFFERENT_WORKER);
            if (children == null) {
                return;
            }
            var future = toCombinedFuture(children);
            try {
                if (future.isDone()) {
                    // no need to release worker lease
                    future.join();
                } else {
                    runBlocking(future::isDone, () -> {
                        logger.trace(() -> "blocking for forked children : %s".formatted(children));
                        return future.join();
                    });
                }
            } catch (InterruptedException e) {
                currentThread().interrupt();
            }
        }

        private static boolean requiresGlobalReadWriteLock(TestTask testTask) {
            return testTask.getResourceLock().getResources().contains(GLOBAL_READ_WRITE);
        }

        private void executeAll(List<? extends TestTask> children) {
            if (children.isEmpty()) {
                return;
            }
            logger.trace(() -> "running %d children directly".formatted(children.size()));
            if (children.size() == 1) {
                executeTask(children.get(0));
                return;
            }
            for (var testTask : children) {
                executeTask(testTask);
            }
        }

        private boolean executeStolenWork(WorkQueue.Entry entry, BlockingMode blockingMode) {
            return switch(blockingMode) {
                case NON_BLOCKING ->
                    tryExecute(entry);
                case BLOCKING ->
                    {
                        execute(entry);
                        yield true;
                    }
            };
        }

        private boolean tryExecute(WorkQueue.Entry entry) {
            try {
                var executed = tryExecuteTask(entry.task);
                if (executed) {
                    entry.future.complete(null);
                }
                return executed;
            } catch (Throwable t) {
                entry.future.completeExceptionally(t);
                return true;
            }
        }

        private void execute(WorkQueue.Entry entry) {
            try {
                executeTask(entry.task);
            } catch (Throwable t) {
                entry.future.completeExceptionally(t);
            } finally {
                entry.future.complete(null);
            }
        }

        @SuppressWarnings("try")
        private void executeTask(TestTask testTask) {
            var executed = tryExecuteTask(testTask);
            if (!executed) {
                var resourceLock = testTask.getResourceLock();
                try (var ignored = runBlocking(() -> false, () -> {
                    logger.trace(() -> "blocking for resource lock: " + resourceLock);
                    return resourceLock.acquire();
                })) {
                    logger.trace(() -> "acquired resource lock: " + resourceLock);
                    doExecute(testTask);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } finally {
                    logger.trace(() -> "released resource lock: " + resourceLock);
                }
            }
        }

        private boolean tryExecuteTask(TestTask testTask) {
            var resourceLock = testTask.getResourceLock();
            if (resourceLock.tryAcquire()) {
                logger.trace(() -> "acquired resource lock: " + resourceLock);
                try (resourceLock) {
                    doExecute(testTask);
                    return true;
                } finally {
                    logger.trace(() -> "released resource lock: " + resourceLock);
                }
            } else {
                logger.trace(() -> "failed to acquire resource lock: " + resourceLock);
            }
            return false;
        }

        private void doExecute(TestTask testTask) {
            logger.trace(() -> "executing: " + testTask);
            stateStack.push(new State());
            try {
                testTask.execute();
            } finally {
                stateStack.pop();
                logger.trace(() -> "finished executing: " + testTask);
            }
        }

        private static CompletableFuture<?> toCombinedFuture(List<WorkQueue.Entry> entries) {
            if (entries.size() == 1) {
                return entries.get(0).future();
            }
            var futures = entries.stream().map(WorkQueue.Entry::future).toArray(CompletableFuture<?>[]::new);
            return CompletableFuture.allOf(futures);
        }

        private int nextChildIndex() {
            return stateStack.element().nextChildIndex();
        }

        private void trackSubmittedChild(WorkQueue.Entry entry) {
            stateStack.element().trackSubmittedChild(entry);
        }

        private void tryToStealWorkFromSubmittedChildren() {
            var currentState = stateStack.element();
            var currentSubmittedChildren = currentState.submittedChildren;
            if (currentSubmittedChildren == null || currentSubmittedChildren.isEmpty()) {
                return;
            }
            currentSubmittedChildren.sort(WorkQueue.Entry.CHILD_COMPARATOR);
            var iterator = currentSubmittedChildren.iterator();
            while (iterator.hasNext()) {
                WorkQueue.Entry entry = iterator.next();
                var result = tryToStealWork(entry, BlockingMode.NON_BLOCKING);
                if (result.isExecuted()) {
                    iterator.remove();
                }
            }
            currentState.clearIfEmpty();
        }

        private static class State {

            private int nextChildIndex = 0;

            @Nullable
            private List<WorkQueue.Entry> submittedChildren;

            private void trackSubmittedChild(WorkQueue.Entry entry) {
                if (submittedChildren == null) {
                    submittedChildren = new ArrayList<>();
                }
                submittedChildren.add(entry);
            }

            private void clearIfEmpty() {
                if (submittedChildren != null && submittedChildren.isEmpty()) {
                    submittedChildren = null;
                }
            }

            private int nextChildIndex() {
                return nextChildIndex++;
            }
        }

        private enum WorkStealResult {

            EXECUTED_BY_DIFFERENT_WORKER, RESOURCE_LOCK_UNAVAILABLE, EXECUTED_BY_THIS_WORKER;

            private boolean isExecuted() {
                return this != RESOURCE_LOCK_UNAVAILABLE;
            }
        }

        private interface BlockingAction<T> {

            T run() throws InterruptedException;
        }
    }

    private static class WorkStealingFuture extends BlockingAwareFuture<@Nullable Void> {

        private final WorkQueue.Entry entry;

        WorkStealingFuture(WorkQueue.Entry entry) {
            super(entry.future);
            this.entry = entry;
        }

        @Override
        @Nullable
        protected Void handle(Callable<@Nullable Void> callable) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private enum BlockingMode {

        NON_BLOCKING, BLOCKING
    }

    private static class WorkQueue implements Iterable<WorkQueue.Entry> {

        private final Set<Entry> queue = new ConcurrentSkipListSet<>(Entry.QUEUE_COMPARATOR);

        Entry add(TestTask task, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void addAll(Collection<Entry> entries) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reAdd(Entry entry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Entry doAdd(Entry entry) {
            var added = queue.add(entry);
            if (!added) {
                throw new IllegalStateException("Could not add entry to the queue for task: " + entry.task);
            }
            return entry;
        }

        boolean remove(Entry entry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Iterator<Entry> iterator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final class Entry {

            private static final Comparator<Entry> QUEUE_COMPARATOR = //
            comparing(Entry::level).reversed().thenComparing(// tests before containers
            Entry::isContainer).thenComparing(//
            Entry::index).thenComparing(Entry::uniqueId, new SameLengthUniqueIdComparator());

            private static final Comparator<Entry> CHILD_COMPARATOR = // containers before tests
            comparing(Entry::isContainer).reversed().thenComparing(Entry::index);

            private final TestTask task;

            private final CompletableFuture<@Nullable Void> future;

            private final int index;

            @SuppressWarnings("FutureReturnValueIgnored")
            Entry(TestTask task, int index) {
                this.future = new CompletableFuture<>();
                this.future.whenComplete((__, t) -> {
                    if (t == null) {
                        logger.trace(() -> "completed normally: " + task);
                    } else {
                        logger.trace(t, () -> "completed exceptionally: " + task);
                    }
                });
                this.task = task;
                this.index = index;
            }

            private int index() {
                return this.index;
            }

            private int level() {
                return uniqueId().getSegments().size();
            }

            private boolean isContainer() {
                return task.getTestDescriptor().isContainer();
            }

            private UniqueId uniqueId() {
                return task.getTestDescriptor().getUniqueId();
            }

            CompletableFuture<@Nullable Void> future() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean equals(Object obj) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public int hashCode() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public String toString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private static class SameLengthUniqueIdComparator implements Comparator<UniqueId> {

                @Override
                public int compare(UniqueId a, UniqueId b) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                private static int compareBy(UniqueId.Segment a, UniqueId.Segment b) {
                    int result = a.getType().compareTo(b.getType());
                    if (result != 0) {
                        return result;
                    }
                    return a.getValue().compareTo(b.getValue());
                }
            }
        }
    }

    static class WorkerLeaseManager {

        private final int parallelism;

        private final Semaphore semaphore;

        private final Consumer<BooleanSupplier> compensation;

        WorkerLeaseManager(int parallelism, Consumer<BooleanSupplier> onRelease) {
            this.parallelism = parallelism;
            this.semaphore = new Semaphore(parallelism);
            this.compensation = onRelease;
        }

        @Nullable
        WorkerLease tryAcquire() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private ReacquisitionToken release(BooleanSupplier doneCondition) {
            semaphore.release();
            logger.trace(() -> "release worker lease (available: %d)".formatted(semaphore.availablePermits()));
            compensation.accept(doneCondition);
            return new ReacquisitionToken();
        }

        private class ReacquisitionToken {

            private boolean used = false;

            void reacquire() throws InterruptedException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class WorkerLease {

        private final Function<BooleanSupplier, WorkerLeaseManager.ReacquisitionToken> releaseAction;

        private WorkerLeaseManager.@Nullable ReacquisitionToken reacquisitionToken;

        WorkerLease(Function<BooleanSupplier, WorkerLeaseManager.ReacquisitionToken> releaseAction) {
            this.releaseAction = releaseAction;
        }

        public void release() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void release(BooleanSupplier doneCondition) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reacquire() throws InterruptedException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private record LeaseAwareRejectedExecutionHandler(WorkerLeaseManager workerLeaseManager) implements RejectedExecutionHandler {

        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
