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

import static java.util.stream.Collectors.toCollection;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_METHOD;
import static org.junit.jupiter.engine.descriptor.LifecycleMethodUtils.validateClassTemplateInvocationLifecycleMethodsAreDeclaredCorrectly;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.junit.jupiter.api.ClassTemplate;
import org.junit.jupiter.api.extension.ClassTemplateInvocationContext;
import org.junit.jupiter.api.extension.ClassTemplateInvocationContextProvider;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestInstances;
import org.junit.jupiter.api.parallel.ResourceLocksProvider;
import org.junit.jupiter.engine.execution.ExtensionContextSupplier;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.jupiter.engine.extension.ExtensionRegistry;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestTag;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.discovery.DiscoveryIssueReporter;
import org.junit.platform.engine.support.hierarchical.ExclusiveResource;
import org.junit.platform.engine.support.hierarchical.Node;

/**
 * @since 5.13
 */
@API(status = INTERNAL, since = "5.13")
public class ClassTemplateTestDescriptor extends ClassBasedTestDescriptor implements Filterable {

    public static final String STANDALONE_CLASS_SEGMENT_TYPE = "class-template";

    public static final String NESTED_CLASS_SEGMENT_TYPE = "nested-class-template";

    private final Map<Integer, Collection<? extends TestDescriptor>> childrenPrototypesByIndex = new HashMap<>();

    private final List<TestDescriptor> childrenPrototypes = new ArrayList<>();

    private final ClassBasedTestDescriptor delegate;

    private final DynamicDescendantFilter dynamicDescendantFilter;

    public ClassTemplateTestDescriptor(UniqueId uniqueId, ClassBasedTestDescriptor delegate) {
        this(uniqueId, delegate, new DynamicDescendantFilter());
    }

    private ClassTemplateTestDescriptor(UniqueId uniqueId, ClassBasedTestDescriptor delegate, DynamicDescendantFilter dynamicDescendantFilter) {
        super(uniqueId, delegate.getTestClass(), delegate.getDisplayName(), delegate.configuration);
        this.delegate = delegate;
        this.dynamicDescendantFilter = dynamicDescendantFilter;
    }

    // --- TestDescriptor ------------------------------------------------------
    @Override
    public Set<TestTag> getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Validatable ---------------------------------------------------------
    @Override
    protected void validateCoreLifecycleMethods(DiscoveryIssueReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void validateClassTemplateInvocationLifecycleMethods(DiscoveryIssueReporter reporter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Filterable ----------------------------------------------------------
    @Override
    public DynamicDescendantFilter getDynamicDescendantFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- JupiterTestDescriptor -----------------------------------------------
    @Override
    protected JupiterTestDescriptor copyIncludingDescendants(UnaryOperator<UniqueId> uniqueIdTransformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ClassTemplateTestDescriptor withUniqueId(UnaryOperator<UniqueId> uniqueIdTransformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestDescriptor ------------------------------------------------------
    @Override
    public void prune() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean mayRegisterTests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestClassAware ------------------------------------------------------
    @Override
    public List<Class<?>> getEnclosingTestClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- ClassBasedTestDescriptor --------------------------------------------
    @Override
    public TestInstances instantiateTestClass(JupiterEngineExecutionContext parentExecutionContext, ExtensionContextSupplier extensionContext, ExtensionRegistry registry, JupiterEngineExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- ResourceLockAware ---------------------------------------------------
    @Override
    public Function<ResourceLocksProvider, Set<ResourceLocksProvider.Lock>> getResourceLocksProviderEvaluator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Node ----------------------------------------------------------------
    @Override
    public Set<ExclusiveResource> getExclusiveResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cleanUp(JupiterEngineExecutionContext context) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JupiterEngineExecutionContext execute(JupiterEngineExecutionContext context, DynamicTestExecutor dynamicTestExecutor) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class ClassTemplateExecutor extends TemplateExecutor<ClassTemplateInvocationContextProvider, ClassTemplateInvocationContext> {

        ClassTemplateExecutor() {
            super(ClassTemplateTestDescriptor.this, ClassTemplateInvocationContextProvider.class);
        }

        @Override
        boolean supports(ClassTemplateInvocationContextProvider provider, ExtensionContext extensionContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getNoRegisteredProviderErrorMessage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        Stream<? extends ClassTemplateInvocationContext> provideContexts(ClassTemplateInvocationContextProvider provider, ExtensionContext extensionContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean mayReturnZeroContexts(ClassTemplateInvocationContextProvider provider, ExtensionContext extensionContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected String getZeroContextsProvidedErrorMessage(ClassTemplateInvocationContextProvider provider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        UniqueId createInvocationUniqueId(UniqueId parentUniqueId, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        TestDescriptor createInvocationTestDescriptor(UniqueId uniqueId, ClassTemplateInvocationContext invocationContext, int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Stream<? extends TestDescriptor> collectChildren(int index, UniqueId invocationUniqueId) {
            if (ClassTemplateTestDescriptor.this.childrenPrototypesByIndex.containsKey(index)) {
                return ClassTemplateTestDescriptor.this.childrenPrototypesByIndex.remove(index).stream();
            }
            UnaryOperator<UniqueId> transformer = new UniqueIdPrefixTransformer(getUniqueId(), invocationUniqueId);
            return //
            ClassTemplateTestDescriptor.this.childrenPrototypes.stream().map(//
            JupiterTestDescriptor.class::cast).map(it -> it.copyIncludingDescendants(transformer));
        }
    }
}
