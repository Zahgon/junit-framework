/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.discovery;

import static java.util.Comparator.comparing;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.UnrecoverableExceptions;
import org.junit.platform.engine.DiscoveryIssue;
import org.junit.platform.engine.DiscoveryIssue.Severity;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.support.discovery.DiscoveryIssueReporter;

/**
 * Abstract base class for {@linkplain TestDescriptor.Visitor visitors} that
 * order children nodes.
 *
 * @since 5.8
 */
abstract class AbstractOrderingVisitor implements TestDescriptor.Visitor {

    private final DiscoveryIssueReporter issueReporter;

    AbstractOrderingVisitor(DiscoveryIssueReporter issueReporter) {
        this.issueReporter = issueReporter;
    }

    /**
     * @param <PARENT> the parent container type to search in for matching children
     */
    @SuppressWarnings("unchecked")
    protected <PARENT extends TestDescriptor> void doWithMatchingDescriptor(Class<PARENT> parentTestDescriptorType, TestDescriptor testDescriptor, Consumer<PARENT> action, Function<PARENT, String> errorMessageBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param <CHILD> the type of children (containers or tests) to order
     */
    protected <PARENT extends TestDescriptor, CHILD extends TestDescriptor, WRAPPER extends AbstractAnnotatedDescriptorWrapper<?>> void orderChildrenTestDescriptors(PARENT parentTestDescriptor, Class<CHILD> matchingChildrenType, Optional<Consumer<CHILD>> validationAction, Function<CHILD, WRAPPER> descriptorWrapperFactory, DescriptorWrapperOrderer<PARENT, ?, WRAPPER> descriptorWrapperOrderer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void reportWarning(TestDescriptor parentTestDescriptor, String message) {
        issueReporter.reportIssue(//
        DiscoveryIssue.builder(Severity.WARNING, message).source(parentTestDescriptor.getSource()));
    }

    protected abstract boolean shouldNonMatchingDescriptorsComeBeforeOrderedOnes();

    /**
     * @param <WRAPPER> the wrapper type for the children to order
     */
    protected static class DescriptorWrapperOrderer<PARENT extends TestDescriptor, ORDERER, WRAPPER> {

        private static final DescriptorWrapperOrderer<?, ?, ?> NOOP = new DescriptorWrapperOrderer<>(null, null, (__, ___) -> "", (__, ___) -> "");

        @SuppressWarnings("unchecked")
        static <PARENT extends TestDescriptor, ORDERER, WRAPPER extends AbstractAnnotatedDescriptorWrapper<?>> DescriptorWrapperOrderer<PARENT, ORDERER, WRAPPER> noop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        private final ORDERER orderer;

        @Nullable
        private final OrderingAction<PARENT, WRAPPER> orderingAction;

        private final MessageGenerator<PARENT> descriptorsAddedMessageGenerator;

        private final MessageGenerator<PARENT> descriptorsRemovedMessageGenerator;

        DescriptorWrapperOrderer(@Nullable ORDERER orderer, @Nullable OrderingAction<PARENT, WRAPPER> orderingAction, MessageGenerator<PARENT> descriptorsAddedMessageGenerator, MessageGenerator<PARENT> descriptorsRemovedMessageGenerator) {
            this.orderer = orderer;
            this.orderingAction = orderingAction;
            this.descriptorsAddedMessageGenerator = descriptorsAddedMessageGenerator;
            this.descriptorsRemovedMessageGenerator = descriptorsRemovedMessageGenerator;
        }

        @Nullable
        ORDERER getOrderer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean canOrderWrappers() {
            return this.orderingAction != null;
        }

        private void orderWrappers(PARENT parentTestDescriptor, List<WRAPPER> wrappers, Consumer<String> errorHandler) {
            List<WRAPPER> orderedWrappers = new ArrayList<>(wrappers);
            requireNonNull(this.orderingAction).order(parentTestDescriptor, orderedWrappers);
            Map<Object, Integer> distinctWrappersToIndex = distinctWrappersToIndex(orderedWrappers);
            int difference = orderedWrappers.size() - wrappers.size();
            int distinctDifference = distinctWrappersToIndex.size() - wrappers.size();
            if (difference > 0) {
                // difference >= distinctDifference
                reportDescriptorsAddedWarning(difference, errorHandler, parentTestDescriptor);
            }
            if (distinctDifference < 0) {
                // distinctDifference <= difference
                reportDescriptorsRemovedWarning(distinctDifference, errorHandler, parentTestDescriptor);
            }
            wrappers.sort(comparing(wrapper -> distinctWrappersToIndex.getOrDefault(wrapper, -1)));
        }

        private Map<Object, Integer> distinctWrappersToIndex(List<?> wrappers) {
            Map<Object, Integer> toIndex = new HashMap<>();
            for (int i = 0; i < wrappers.size(); i++) {
                // Avoid ClassCastException if a misbehaving ordering action added a non-WRAPPER
                Object wrapper = wrappers.get(i);
                if (!toIndex.containsKey(wrapper)) {
                    toIndex.put(wrapper, i);
                }
            }
            return toIndex;
        }

        private void reportDescriptorsAddedWarning(int number, Consumer<String> errorHandler, PARENT parentTestDescriptor) {
            errorHandler.accept(this.descriptorsAddedMessageGenerator.generateMessage(parentTestDescriptor, number));
        }

        private void reportDescriptorsRemovedWarning(int number, Consumer<String> errorHandler, PARENT parentTestDescriptor) {
            errorHandler.accept(this.descriptorsRemovedMessageGenerator.generateMessage(parentTestDescriptor, Math.abs(number)));
        }
    }

    @FunctionalInterface
    protected interface OrderingAction<PARENT extends TestDescriptor, WRAPPER> {

        void order(PARENT testDescriptor, List<WRAPPER> wrappers);
    }

    @FunctionalInterface
    protected interface MessageGenerator<PARENT extends TestDescriptor> {

        String generateMessage(PARENT testDescriptor, int number);
    }
}
