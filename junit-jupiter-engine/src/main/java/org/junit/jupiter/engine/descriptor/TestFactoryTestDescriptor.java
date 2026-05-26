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
import static org.junit.jupiter.engine.descriptor.MethodSourceSupport.METHOD_SCHEME;
import static org.junit.platform.engine.support.descriptor.ClassSource.CLASS_SCHEME;
import static org.junit.platform.engine.support.descriptor.ClasspathResourceSource.CLASSPATH_SCHEME;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.DynamicContainer;
import org.junit.jupiter.api.DynamicNode;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.InvocationInterceptor;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.InterceptingExecutableInvoker;
import org.junit.jupiter.engine.execution.InterceptingExecutableInvoker.ReflectiveInterceptorCall;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.util.CollectionUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.TestSource;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.descriptor.ClassSource;
import org.junit.platform.engine.support.descriptor.ClasspathResourceSource;
import org.junit.platform.engine.support.descriptor.UriSource;

/**
 * {@link org.junit.platform.engine.TestDescriptor TestDescriptor} for
 * {@link org.junit.jupiter.api.TestFactory @TestFactory} methods.
 *
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public class TestFactoryTestDescriptor extends TestMethodTestDescriptor implements Filterable {

    public static final String SEGMENT_TYPE = "test-factory";

    public static final String DYNAMIC_CONTAINER_SEGMENT_TYPE = "dynamic-container";

    public static final String DYNAMIC_TEST_SEGMENT_TYPE = "dynamic-test";

    private static final ReflectiveInterceptorCall<Method, @Nullable Object> interceptorCall = InvocationInterceptor::interceptTestFactoryMethod;

    private static final InterceptingExecutableInvoker executableInvoker = new InterceptingExecutableInvoker();

    private final DynamicDescendantFilter dynamicDescendantFilter;

    public TestFactoryTestDescriptor(UniqueId uniqueId, Class<?> testClass, Method testMethod, Supplier<List<Class<?>>> enclosingInstanceTypes, JupiterConfiguration configuration) {
        super(uniqueId, testClass, testMethod, enclosingInstanceTypes, configuration);
        this.dynamicDescendantFilter = new DynamicDescendantFilter();
    }

    private TestFactoryTestDescriptor(UniqueId uniqueId, String displayName, Class<?> testClass, Method testMethod, JupiterConfiguration configuration, DynamicDescendantFilter dynamicDescendantFilter) {
        super(uniqueId, displayName, testClass, testMethod, configuration);
        this.dynamicDescendantFilter = dynamicDescendantFilter;
    }

    // --- JupiterTestDescriptor -----------------------------------------------
    @Override
    protected TestFactoryTestDescriptor withUniqueId(UnaryOperator<UniqueId> uniqueIdTransformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Filterable ----------------------------------------------------------
    @Override
    public DynamicDescendantFilter getDynamicDescendantFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestDescriptor ------------------------------------------------------
    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean mayRegisterTests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Node ----------------------------------------------------------------
    @Override
    protected void invokeTestMethod(JupiterEngineExecutionContext context, DynamicTestExecutor dynamicTestExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private Stream<DynamicNode> toDynamicNodeStream(@Nullable Object testFactoryMethodResult) {
        if (testFactoryMethodResult == null) {
            throw new JUnitException("@TestFactory method must not return null");
        }
        if (testFactoryMethodResult instanceof DynamicNode node) {
            return Stream.of(node);
        }
        return (Stream<DynamicNode>) CollectionUtils.toStream(testFactoryMethodResult);
    }

    private JUnitException invalidReturnTypeException(Throwable cause) {
        String message = "Objects produced by @TestFactory method '%s' must be of type %s.".formatted(getTestMethod().toGenericString(), DynamicNode.class.getName());
        return new JUnitException(message, cause);
    }

    static Optional<JupiterTestDescriptor> createDynamicDescriptor(JupiterTestDescriptor parent, DynamicNode node, int index, TestSource defaultTestSource, DynamicDescendantFilter dynamicDescendantFilter, JupiterConfiguration configuration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.3
     */
    static TestSource fromUri(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override {@link TestMethodTestDescriptor#nodeSkipped} as a no-op, since
     * the {@code TestWatcher} API is not supported for {@code @TestFactory}
     * containers.
     *
     * @since 5.4
     */
    @Override
    public void nodeSkipped(JupiterEngineExecutionContext context, TestDescriptor descriptor, SkipResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override {@link TestMethodTestDescriptor#nodeFinished} as a no-op, since
     * the {@code TestWatcher} API is not supported for {@code @TestFactory}
     * containers.
     *
     * @since 5.4
     */
    @Override
    public void nodeFinished(JupiterEngineExecutionContext context, TestDescriptor descriptor, TestExecutionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
