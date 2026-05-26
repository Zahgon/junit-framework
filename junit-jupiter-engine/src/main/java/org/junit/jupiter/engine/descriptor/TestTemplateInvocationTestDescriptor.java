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

import static java.util.Collections.emptySet;
import static java.util.Objects.requireNonNull;
import static org.apiguardian.api.API.Status.INTERNAL;
import java.lang.reflect.Method;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.UnaryOperator;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.InvocationInterceptor;
import org.junit.jupiter.api.extension.TestTemplateInvocationContext;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.InterceptingExecutableInvoker.ReflectiveInterceptorCall.VoidMethodInterceptorCall;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.jupiter.engine.extension.MutableExtensionRegistry;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.hierarchical.ExclusiveResource;

/**
 * {@link TestDescriptor} for a {@link org.junit.jupiter.api.TestTemplate @TestTemplate}
 * invocation.
 *
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public class TestTemplateInvocationTestDescriptor extends TestMethodTestDescriptor {

    public static final String SEGMENT_TYPE = "test-template-invocation";

    private static final VoidMethodInterceptorCall interceptorCall = InvocationInterceptor::interceptTestTemplateMethod;

    @Nullable
    private TestTemplateInvocationContext invocationContext;

    private final int index;

    TestTemplateInvocationTestDescriptor(UniqueId uniqueId, Class<?> testClass, Method templateMethod, TestTemplateInvocationContext invocationContext, int index, JupiterConfiguration configuration) {
        super(uniqueId, invocationContext.getDisplayName(index), testClass, templateMethod, configuration, interceptorCall);
        this.invocationContext = invocationContext;
        this.index = index;
    }

    // --- JupiterTestDescriptor -----------------------------------------------
    @Override
    protected TestTemplateInvocationTestDescriptor withUniqueId(UnaryOperator<UniqueId> uniqueIdTransformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestDescriptor ------------------------------------------------------
    @Override
    public Set<ExclusiveResource> getExclusiveResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected OptionalInt getLegacyReportingIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MutableExtensionRegistry populateNewExtensionRegistry(JupiterEngineExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void prepareExtensionContext(ExtensionContext extensionContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void after(JupiterEngineExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TestTemplateInvocationContext requiredInvocationContext() {
        return requireNonNull(this.invocationContext);
    }
}
