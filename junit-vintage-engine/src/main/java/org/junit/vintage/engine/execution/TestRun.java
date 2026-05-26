/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.vintage.engine.execution;

import static java.util.Collections.emptyList;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toCollection;
import static java.util.stream.Collectors.toMap;
import static java.util.stream.Stream.concat;
import static org.junit.platform.engine.TestExecutionResult.failed;
import static org.junit.platform.engine.TestExecutionResult.successful;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.runner.Description;
import org.junit.vintage.engine.descriptor.RunnerTestDescriptor;
import org.junit.vintage.engine.descriptor.VintageTestDescriptor;
import org.opentest4j.MultipleFailuresError;

/**
 * @since 4.12
 */
class TestRun {

    private final RunnerTestDescriptor runnerTestDescriptor;

    private final Set<TestDescriptor> runnerDescendants;

    private final Map<Description, VintageDescriptors> descriptionToDescriptors;

    private final Map<TestDescriptor, List<TestExecutionResult>> executionResults = new LinkedHashMap<>();

    private final Set<TestDescriptor> skippedDescriptors = new LinkedHashSet<>();

    private final Set<TestDescriptor> startedDescriptors = new HashSet<>();

    private final Map<TestDescriptor, EventType> inProgressDescriptors = new LinkedHashMap<>();

    private final Set<TestDescriptor> finishedDescriptors = new LinkedHashSet<>();

    private final ThreadLocal<Deque<VintageTestDescriptor>> inProgressDescriptorsByStartingThread = ThreadLocal.withInitial(ArrayDeque::new);

    TestRun(RunnerTestDescriptor runnerTestDescriptor) {
        this.runnerTestDescriptor = runnerTestDescriptor;
        runnerDescendants = new LinkedHashSet<>(runnerTestDescriptor.getDescendants());
        // @formatter:off
        descriptionToDescriptors = concat(Stream.of(runnerTestDescriptor), runnerDescendants.stream()).map(VintageTestDescriptor.class::cast).collect(toMap(VintageTestDescriptor::getDescription, VintageDescriptors::new, VintageDescriptors::merge, HashMap::new));
        // @formatter:on
    }

    void registerDynamicTest(VintageTestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RunnerTestDescriptor getRunnerTestDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Collection<TestDescriptor> getInProgressTestDescriptorsWithSyntheticStartEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Collection<TestDescriptor> getInProgressTestDescriptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isDescendantOfRunnerTestDescriptor(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean hasSyntheticStartEvent(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<VintageTestDescriptor> lookupNextTestDescriptor(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<VintageTestDescriptor> lookupCurrentTestDescriptor(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<VintageTestDescriptor> lookupUnambiguouslyOrApplyFallback(Description description, Function<VintageDescriptors, Optional<VintageTestDescriptor>> fallback) {
        VintageDescriptors vintageDescriptors = descriptionToDescriptors.getOrDefault(description, VintageDescriptors.NONE);
        Optional<VintageTestDescriptor> result = vintageDescriptors.getUnambiguously(description);
        if (result.isEmpty()) {
            result = fallback.apply(vintageDescriptors);
        }
        return result;
    }

    void markSkipped(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isNotSkipped(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isSkipped(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void markStarted(TestDescriptor testDescriptor, EventType eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private VintageDescriptors getVintageDescriptors(VintageTestDescriptor vintageDescriptor) {
        return requireNonNull(descriptionToDescriptors.get(vintageDescriptor.getDescription()), () -> "No descriptors for " + vintageDescriptor);
    }

    boolean isNotStarted(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void markFinished(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isNotFinished(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isFinished(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean areAllFinishedOrSkipped(Set<? extends TestDescriptor> testDescriptors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isFinishedOrSkipped(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void storeResult(TestDescriptor testDescriptor, TestExecutionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TestExecutionResult getStoredResultOrSuccessful(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class VintageDescriptors {

        private static final VintageDescriptors NONE = new VintageDescriptors(emptyList());

        private final List<VintageTestDescriptor> descriptors;

        private int skippedOrStartedCount;

        static VintageDescriptors merge(VintageDescriptors a, VintageDescriptors b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        VintageDescriptors(VintageTestDescriptor vintageTestDescriptor) {
            this();
            add(vintageTestDescriptor);
        }

        VintageDescriptors() {
            this(new ArrayList<>(1));
        }

        VintageDescriptors(List<VintageTestDescriptor> descriptors) {
            this.descriptors = descriptors;
        }

        void add(VintageTestDescriptor descriptor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the {@link TestDescriptor} that represents the specified
         * {@link Description}.
         *
         * <p>There are edge cases where multiple {@link Description Descriptions}
         * with the same {@code uniqueId} exist, e.g. when using overloaded methods
         * to define {@linkplain org.junit.experimental.theories.Theory theories}.
         * In this case, we try to find the correct {@link TestDescriptor} by
         * checking for object identity on the {@link Description} it represents.
         *
         * @param description the {@code Description} to look up
         */
        @SuppressWarnings("ReferenceEquality")
        Optional<VintageTestDescriptor> getUnambiguously(Description description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void incrementSkippedOrStarted() {
            skippedOrStartedCount++;
        }

        private Optional<VintageTestDescriptor> getNextUnstarted() {
            if (skippedOrStartedCount < descriptors.size()) {
                return Optional.of(descriptors.get(skippedOrStartedCount));
            }
            return Optional.empty();
        }
    }
}
