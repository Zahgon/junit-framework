/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.descriptor;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.jupiter.api.parallel.ResourceLockTarget.CHILDREN;
import static org.junit.jupiter.engine.descriptor.DisplayNameUtils.determineDisplayNameForMethod;
import static org.junit.jupiter.engine.descriptor.ResourceLockAware.enclosingInstanceTypesDependentResourceLocksProviderEvaluator;
import static org.junit.platform.commons.util.CollectionUtils.forEachInReverseOrder;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.junit.jupiter.api.parallel.ResourceLocksProvider;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.util.ClassUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ReflectionUtils;
import org.junit.platform.commons.util.UnrecoverableExceptions;
import org.junit.platform.engine.DiscoveryIssue;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestTag;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.descriptor.MethodSource;
import org.junit.platform.engine.support.discovery.DiscoveryIssueReporter;

/**
 * Base class for {@link TestDescriptor TestDescriptors} based on Java methods.
 *
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public abstract class MethodBasedTestDescriptor extends JupiterTestDescriptor implements ResourceLockAware, TestClassAware, Validatable {

    private static final Logger logger = LoggerFactory.getLogger(MethodBasedTestDescriptor.class);

    private final MethodInfo methodInfo;

    MethodBasedTestDescriptor(UniqueId uniqueId, Class<?> testClass, Method testMethod, Supplier<List<Class<?>>> enclosingInstanceTypes, JupiterConfiguration configuration) {
        this(uniqueId, determineDisplayNameForMethod(enclosingInstanceTypes, testClass, testMethod, configuration), testClass, testMethod, configuration);
    }

    MethodBasedTestDescriptor(UniqueId uniqueId, String displayName, Class<?> testClass, Method testMethod, JupiterConfiguration configuration) {
        super(uniqueId, displayName, MethodSource.from(testClass, testMethod), configuration);
        this.methodInfo = new MethodInfo(testClass, testMethod);
    }

    public final Method getTestMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestDescriptor ------------------------------------------------------
    @Override
    public final Set<TestTag> getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final String getLegacyReportingBaseName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestClassAware ------------------------------------------------------
    @Override
    public final Class<?> getTestClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Class<?>> getEnclosingTestClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Validatable ---------------------------------------------------------
    @Override
    public void validate(DiscoveryIssueReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Node ----------------------------------------------------------------
    @Override
    public ExclusiveResourceCollector getExclusiveResourceCollector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Function<ResourceLocksProvider, Set<ResourceLocksProvider.Lock>> getResourceLocksProviderEvaluator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Optional<ExecutionMode> getExplicitExecutionMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Invoke {@link TestWatcher#testDisabled(ExtensionContext, Optional)} on each
     * registered {@link TestWatcher}, in registration order.
     *
     * @since 5.4
     */
    @Override
    public void nodeSkipped(JupiterEngineExecutionContext context, TestDescriptor descriptor, SkipResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    protected void invokeTestWatchers(JupiterEngineExecutionContext context, boolean reverseOrder, Consumer<TestWatcher> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class MethodInfo {

        private final List<DiscoveryIssue> discoveryIssues = new ArrayList<>();

        private final Class<?> testClass;

        private final Method testMethod;

        /**
         * Set of method-level tags; does not contain tags from parent.
         */
        private final Set<TestTag> tags;

        MethodInfo(Class<?> testClass, Method testMethod) {
            this.testClass = Preconditions.notNull(testClass, "Class must not be null");
            this.testMethod = testMethod;
            this.tags = //
            getTags(//
            testMethod, //
            () -> "method '%s'".formatted(testMethod.toGenericString()), // Use _declaring_ class here because that's where the `@Tag` annotation is declared
            //
            () -> MethodSource.from(testMethod.getDeclaringClass(), testMethod), discoveryIssues::add);
        }
    }
}
