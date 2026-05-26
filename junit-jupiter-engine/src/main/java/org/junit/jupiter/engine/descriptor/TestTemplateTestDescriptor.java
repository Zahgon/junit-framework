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
import static org.junit.jupiter.engine.descriptor.ExtensionUtils.populateNewExtensionRegistryFromExtendWithAnnotation;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestInstances;
import org.junit.jupiter.api.extension.TestTemplateInvocationContext;
import org.junit.jupiter.api.extension.TestTemplateInvocationContextProvider;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.jupiter.engine.extension.MutableExtensionRegistry;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.UniqueId;

/**
 * {@link TestDescriptor} for {@link org.junit.jupiter.api.TestTemplate @TestTemplate}
 * methods.
 *
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public class TestTemplateTestDescriptor extends MethodBasedTestDescriptor implements Filterable {

    public static final String SEGMENT_TYPE = "test-template";

    private final DynamicDescendantFilter dynamicDescendantFilter;

    public TestTemplateTestDescriptor(UniqueId uniqueId, Class<?> testClass, Method templateMethod, Supplier<List<Class<?>>> enclosingInstanceTypes, JupiterConfiguration configuration) {
        super(uniqueId, testClass, templateMethod, enclosingInstanceTypes, configuration);
        this.dynamicDescendantFilter = new DynamicDescendantFilter();
    }

    private TestTemplateTestDescriptor(UniqueId uniqueId, String displayName, Class<?> testClass, Method templateMethod, JupiterConfiguration configuration, DynamicDescendantFilter dynamicDescendantFilter) {
        super(uniqueId, displayName, testClass, templateMethod, configuration);
        this.dynamicDescendantFilter = dynamicDescendantFilter;
    }

    // --- JupiterTestDescriptor -----------------------------------------------
    @Override
    protected TestTemplateTestDescriptor withUniqueId(UnaryOperator<UniqueId> uniqueIdTransformer) {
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
    public JupiterEngineExecutionContext prepare(JupiterEngineExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JupiterEngineExecutionContext execute(JupiterEngineExecutionContext context, DynamicTestExecutor dynamicTestExecutor) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class TestTemplateExecutor extends TemplateExecutor<TestTemplateInvocationContextProvider, TestTemplateInvocationContext> {

        TestTemplateExecutor() {
            super(TestTemplateTestDescriptor.this, TestTemplateInvocationContextProvider.class);
        }

        @Override
        boolean supports(TestTemplateInvocationContextProvider provider, ExtensionContext extensionContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getNoRegisteredProviderErrorMessage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        Stream<? extends TestTemplateInvocationContext> provideContexts(TestTemplateInvocationContextProvider provider, ExtensionContext extensionContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean mayReturnZeroContexts(TestTemplateInvocationContextProvider provider, ExtensionContext extensionContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getZeroContextsProvidedErrorMessage(TestTemplateInvocationContextProvider provider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        UniqueId createInvocationUniqueId(UniqueId parentUniqueId, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        TestDescriptor createInvocationTestDescriptor(UniqueId uniqueId, TestTemplateInvocationContext invocationContext, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
