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

import static java.util.concurrent.CompletableFuture.completedFuture;
import static org.apiguardian.api.API.Status.DEPRECATED;
import static org.apiguardian.api.API.Status.MAINTAINED;
import static org.junit.platform.engine.support.hierarchical.ExclusiveResource.GLOBAL_READ_WRITE;
import static org.junit.platform.engine.support.hierarchical.Node.ExecutionMode.CONCURRENT;
import static org.junit.platform.engine.support.hierarchical.Node.ExecutionMode.SAME_THREAD;
import java.io.Serial;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.support.hierarchical.ParallelHierarchicalTestExecutorServiceFactory.ParallelExecutorServiceType;

/**
 * A {@link ForkJoinPool}-based
 * {@linkplain HierarchicalTestExecutorService executor service} that executes
 * {@linkplain TestTask test tasks} with the configured parallelism.
 *
 * @since 1.3
 * @see ParallelHierarchicalTestExecutorServiceFactory
 * @see ParallelExecutorServiceType#FORK_JOIN_POOL
 * @see DefaultParallelExecutionConfigurationStrategy
 * @see ForkJoinPool
 */
@API(status = MAINTAINED, since = "1.10")
public class ForkJoinPoolHierarchicalTestExecutorService implements HierarchicalTestExecutorService {

    // package-private for testing
    final ForkJoinPool forkJoinPool;

    private final TaskEventListener taskEventListener;

    private final int parallelism;

    private final ThreadLocal<ThreadLock> threadLocks = ThreadLocal.withInitial(ThreadLock::new);

    /**
     * Create a new {@code ForkJoinPoolHierarchicalTestExecutorService} based on
     * the supplied {@link ConfigurationParameters}.
     *
     * @see DefaultParallelExecutionConfigurationStrategy
     * @deprecated Please use
     * {@link ParallelHierarchicalTestExecutorServiceFactory#create(ConfigurationParameters)}
     * with configuration parameter
     * {@value ParallelHierarchicalTestExecutorServiceFactory#EXECUTOR_SERVICE_PROPERTY_NAME}
     * set to
     * {@link ParallelExecutorServiceType#FORK_JOIN_POOL FORK_JOIN_POOL}
     * instead.
     */
    @API(status = DEPRECATED, since = "6.1")
    @Deprecated(since = "6.1")
    public ForkJoinPoolHierarchicalTestExecutorService(ConfigurationParameters configurationParameters) {
        this(DefaultParallelExecutionConfigurationStrategy.toConfiguration(configurationParameters));
    }

    /**
     * Create a new {@code ForkJoinPoolHierarchicalTestExecutorService} based on
     * the supplied {@link ParallelExecutionConfiguration}.
     *
     * @since 1.7
     * @deprecated Please use
     * {@link ParallelHierarchicalTestExecutorServiceFactory#create(ParallelExecutorServiceType, ParallelExecutionConfiguration)}
     * with
     * {@link ParallelExecutorServiceType#FORK_JOIN_POOL ParallelExecutorServiceType.FORK_JOIN_POOL}
     * instead.
     */
    @API(status = DEPRECATED, since = "6.1")
    @Deprecated(since = "6.1")
    public ForkJoinPoolHierarchicalTestExecutorService(ParallelExecutionConfiguration configuration) {
        this(configuration, TaskEventListener.NOOP);
    }

    ForkJoinPoolHierarchicalTestExecutorService(ParallelExecutionConfiguration configuration, TaskEventListener taskEventListener) {
        forkJoinPool = createForkJoinPool(configuration);
        this.taskEventListener = taskEventListener;
        parallelism = forkJoinPool.getParallelism();
        LoggerFactory.getLogger(getClass()).config(() -> "Using ForkJoinPool with parallelism of " + parallelism);
    }

    private ForkJoinPool createForkJoinPool(ParallelExecutionConfiguration configuration) {
        try {
            return new ForkJoinPool(configuration.getParallelism(), new WorkerThreadFactory(), null, false, configuration.getCorePoolSize(), configuration.getMaxPoolSize(), configuration.getMinimumRunnable(), configuration.getSaturatePredicate(), configuration.getKeepAliveSeconds(), TimeUnit.SECONDS);
        } catch (Exception cause) {
            throw new JUnitException("Failed to create ForkJoinPool", cause);
        }
    }

    @Override
    public Future<@Nullable Void> submit(TestTask testTask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isAlreadyRunningInForkJoinPool() {
        return ForkJoinTask.getPool() == forkJoinPool;
    }

    @Override
    public void invokeAll(List<? extends TestTask> tasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void forkConcurrentTasks(List<? extends TestTask> tasks, Deque<ExclusiveTask> isolatedTasks, Deque<ExclusiveTask> sameThreadTasks, Deque<ExclusiveTask> concurrentTasksInReverseOrder) {
        for (TestTask testTask : tasks) {
            ExclusiveTask exclusiveTask = new ExclusiveTask(testTask);
            if (requiresGlobalReadWriteLock(testTask)) {
                isolatedTasks.add(exclusiveTask);
            } else if (testTask.getExecutionMode() == SAME_THREAD) {
                sameThreadTasks.add(exclusiveTask);
            } else {
                exclusiveTask.fork();
                concurrentTasksInReverseOrder.addFirst(exclusiveTask);
            }
        }
    }

    private static boolean requiresGlobalReadWriteLock(TestTask testTask) {
        return testTask.getResourceLock().getResources().contains(GLOBAL_READ_WRITE);
    }

    private void executeSync(Deque<ExclusiveTask> tasks) {
        for (ExclusiveTask task : tasks) {
            task.execSync();
        }
    }

    private void joinConcurrentTasksInReverseOrderToEnableWorkStealing(Deque<ExclusiveTask> concurrentTasksInReverseOrder) {
        for (ExclusiveTask forkedTask : concurrentTasksInReverseOrder) {
            forkedTask.join();
            resubmitDeferredTasks();
        }
    }

    private void resubmitDeferredTasks() {
        List<ExclusiveTask> deferredTasks = threadLocks.get().deferredTasks;
        for (ExclusiveTask deferredTask : deferredTasks) {
            if (!deferredTask.isDone()) {
                deferredTask.fork();
            }
        }
        deferredTasks.clear();
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // this class cannot not be serialized because TestTask is not Serializable
    @SuppressWarnings({ "serial", "RedundantSuppression" })
    class ExclusiveTask extends ForkJoinTask<@Nullable Void> {

        @Serial
        private static final long serialVersionUID = 1;

        private final TestTask testTask;

        ExclusiveTask(TestTask testTask) {
            this.testTask = testTask;
        }

        /**
         * Always returns {@code null}.
         *
         * @return {@code null} always
         */
        @Override
        public final Void getRawResult() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Requires null completion value.
         */
        @Override
        protected final void setRawResult(Void mustBeNull) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void execSync() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("try")
        @Override
        public boolean exec() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class WorkerThreadFactory implements ForkJoinPool.ForkJoinWorkerThreadFactory {

        private final ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();

        @Override
        public ForkJoinWorkerThread newThread(ForkJoinPool pool) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class WorkerThread extends ForkJoinWorkerThread {

        WorkerThread(ForkJoinPool pool, ClassLoader contextClassLoader) {
            super(pool);
            setContextClassLoader(contextClassLoader);
        }
    }

    static class ThreadLock {

        private final Deque<ResourceLock> locks = new ArrayDeque<>(2);

        private final List<ExclusiveTask> deferredTasks = new ArrayList<>();

        void addDeferredTask(ExclusiveTask task) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        NestedResourceLock withNesting(ResourceLock lock) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean areAllHeldLocksCompatibleWith(ResourceLock lock) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        interface NestedResourceLock extends AutoCloseable {

            @Override
            void close();
        }
    }

    interface TaskEventListener {

        TaskEventListener NOOP = __ -> {
        };

        void deferred(TestTask testTask);
    }
}
