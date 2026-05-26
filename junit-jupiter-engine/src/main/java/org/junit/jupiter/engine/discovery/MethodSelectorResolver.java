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

import static java.util.Collections.emptyList;
import static java.util.Collections.emptySet;
import static java.util.stream.Collectors.toSet;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectUniqueId;
import static org.junit.platform.engine.support.discovery.SelectorResolver.Resolution.matches;
import static org.junit.platform.engine.support.discovery.SelectorResolver.Resolution.unresolved;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.descriptor.Filterable;
import org.junit.jupiter.engine.descriptor.TestClassAware;
import org.junit.jupiter.engine.descriptor.TestFactoryTestDescriptor;
import org.junit.jupiter.engine.descriptor.TestMethodTestDescriptor;
import org.junit.jupiter.engine.descriptor.TestTemplateInvocationTestDescriptor;
import org.junit.jupiter.engine.descriptor.TestTemplateTestDescriptor;
import org.junit.jupiter.engine.discovery.predicates.IsTestFactoryMethod;
import org.junit.jupiter.engine.discovery.predicates.IsTestMethod;
import org.junit.jupiter.engine.discovery.predicates.IsTestTemplateMethod;
import org.junit.jupiter.engine.discovery.predicates.TestClassPredicates;
import org.junit.platform.engine.DiscoveryIssue;
import org.junit.platform.engine.DiscoveryIssue.Severity;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.engine.discovery.IterationSelector;
import org.junit.platform.engine.discovery.MethodSelector;
import org.junit.platform.engine.discovery.NestedMethodSelector;
import org.junit.platform.engine.discovery.UniqueIdSelector;
import org.junit.platform.engine.support.descriptor.MethodSource;
import org.junit.platform.engine.support.discovery.DiscoveryIssueReporter;
import org.junit.platform.engine.support.discovery.SelectorResolver;

/**
 * @since 5.5
 */
class MethodSelectorResolver implements SelectorResolver {

    private static final MethodSegmentResolver methodSegmentResolver = new MethodSegmentResolver();

    private final Predicate<Class<?>> testClassPredicate;

    private final JupiterConfiguration configuration;

    private final DiscoveryIssueReporter issueReporter;

    private final List<MethodType> methodTypes;

    MethodSelectorResolver(JupiterConfiguration configuration, DiscoveryIssueReporter issueReporter) {
        this.configuration = configuration;
        this.issueReporter = issueReporter;
        this.methodTypes = MethodType.allPossibilities(issueReporter);
        this.testClassPredicate = new TestClassPredicates(issueReporter).looksLikeNestedOrStandaloneTestClass;
    }

    @Override
    public Resolution resolve(MethodSelector selector, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Resolution resolve(NestedMethodSelector selector, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Resolution resolve(DiscoverySelector selector, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Resolution resolve(Context context, List<Class<?>> enclosingClasses, Class<?> testClass, Supplier<Method> methodSupplier, BiFunction<TestDescriptor, Supplier<Set<? extends DiscoverySelector>>, Match> matchFactory) {
        if (!testClassPredicate.test(testClass)) {
            return unresolved();
        }
        Method method = methodSupplier.get();
        // @formatter:off
        Set<Match> matches = methodTypes.stream().map(methodType -> methodType.resolve(enclosingClasses, testClass, method, context, configuration)).flatMap(Optional::stream).map(testDescriptor -> matchFactory.apply(testDescriptor, expansionCallback(testDescriptor))).collect(toSet());
        // @formatter:on
        if (matches.size() > 1) {
            Stream<TestDescriptor> testDescriptors = matches.stream().map(Match::getTestDescriptor);
            String message = """
                Possible configuration error: method [%s] resulted in multiple TestDescriptors %s. \
                This is typically the result of annotating a method with multiple competing annotations \
                such as @Test, @RepeatedTest, @ParameterizedTest, @TestFactory, etc.""".formatted(method.toGenericString(), testDescriptors.map(d -> d.getClass().getName()).toList());
            issueReporter.reportIssue(DiscoveryIssue.builder(Severity.WARNING, message).source(MethodSource.from(method)));
        }
        return matches.isEmpty() ? unresolved() : matches(matches);
    }

    @Override
    public Resolution resolve(UniqueIdSelector selector, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Resolution resolve(IterationSelector selector, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Supplier<Set<? extends DiscoverySelector>> expansionCallback(TestDescriptor testDescriptor) {
        return () -> {
            if (testDescriptor instanceof Filterable filterable) {
                filterable.getDynamicDescendantFilter().allowAll();
            }
            return emptySet();
        };
    }

    private static class MethodType {

        static List<MethodType> allPossibilities(DiscoveryIssueReporter issueReporter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private final Predicate<Method> methodPredicate;

        private final TestDescriptorFactory testDescriptorFactory;

        private final String segmentType;

        private final Set<String> dynamicDescendantSegmentTypes;

        private MethodType(Predicate<Method> methodPredicate, TestDescriptorFactory testDescriptorFactory, String segmentType, String... dynamicDescendantSegmentTypes) {
            this.methodPredicate = methodPredicate;
            this.testDescriptorFactory = testDescriptorFactory;
            this.segmentType = segmentType;
            this.dynamicDescendantSegmentTypes = new LinkedHashSet<>(Arrays.asList(dynamicDescendantSegmentTypes));
        }

        Optional<TestDescriptor> resolve(List<Class<?>> enclosingClasses, Class<?> testClass, Method method, Context context, JupiterConfiguration configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private DiscoverySelector selectClass(List<Class<?>> enclosingClasses, Class<?> testClass) {
            if (enclosingClasses.isEmpty()) {
                return DiscoverySelectors.selectClass(testClass);
            }
            return DiscoverySelectors.selectNestedClass(enclosingClasses, testClass);
        }

        Optional<TestDescriptor> resolveUniqueIdIntoTestDescriptor(UniqueId uniqueId, Context context, JupiterConfiguration configuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private TestDescriptor createTestDescriptor(TestDescriptor parent, Class<?> testClass, Method method, JupiterConfiguration configuration) {
            UniqueId uniqueId = createUniqueId(method, parent, testClass);
            return testDescriptorFactory.create(uniqueId, testClass, method, ((TestClassAware) parent)::getEnclosingTestClasses, configuration);
        }

        private UniqueId createUniqueId(Method method, TestDescriptor parent, Class<?> testClass) {
            return parent.getUniqueId().append(segmentType, methodSegmentResolver.formatMethodSpecPart(method, testClass));
        }

        interface TestDescriptorFactory {

            TestDescriptor create(UniqueId uniqueId, Class<?> testClass, Method method, Supplier<List<Class<?>>> enclosingInstanceTypes, JupiterConfiguration configuration);
        }
    }
}
