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
import static org.junit.jupiter.engine.descriptor.CallbackSupport.invokeAfterCallbacks;
import static org.junit.jupiter.engine.descriptor.CallbackSupport.invokeBeforeCallbacks;
import static org.junit.jupiter.engine.extension.MutableExtensionRegistry.createRegistryFrom;
import static org.junit.jupiter.engine.support.JupiterThrowableCollectorFactory.createThrowableCollector;
import java.util.List;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.AfterClassTemplateInvocationCallback;
import org.junit.jupiter.api.extension.BeforeClassTemplateInvocationCallback;
import org.junit.jupiter.api.extension.ClassTemplateInvocationContext;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.parallel.ResourceLocksProvider;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.jupiter.engine.extension.MutableExtensionRegistry;
import org.junit.platform.engine.TestSource;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.hierarchical.ExclusiveResource;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;

/**
 * @since 5.13
 */
@API(status = INTERNAL, since = "5.13")
public class ClassTemplateInvocationTestDescriptor extends JupiterTestDescriptor implements TestClassAware, ResourceLockAware {

    public static final String SEGMENT_TYPE = "class-template-invocation";

    private final ClassTemplateTestDescriptor parent;

    @Nullable
    private ClassTemplateInvocationContext invocationContext;

    private final int index;

    public ClassTemplateInvocationTestDescriptor(UniqueId uniqueId, ClassTemplateTestDescriptor parent, ClassTemplateInvocationContext invocationContext, int index, @Nullable TestSource source, JupiterConfiguration configuration) {
        super(uniqueId, invocationContext.getDisplayName(index), source, configuration);
        this.parent = parent;
        this.invocationContext = invocationContext;
        this.index = index;
    }

    public int getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- JupiterTestDescriptor -----------------------------------------------
    @Override
    protected ClassTemplateInvocationTestDescriptor withUniqueId(UnaryOperator<UniqueId> uniqueIdTransformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestDescriptor ------------------------------------------------------
    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected String getLegacyReportingBaseName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected OptionalInt getLegacyReportingIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- TestClassAware ------------------------------------------------------
    @Override
    public Class<?> getTestClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Class<?>> getEnclosingTestClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- ResourceLockAware ---------------------------------------------------
    @Override
    public ExclusiveResourceCollector getExclusiveResourceCollector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
    public JupiterEngineExecutionContext prepare(JupiterEngineExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SkipResult shouldBeSkipped(JupiterEngineExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JupiterEngineExecutionContext before(JupiterEngineExecutionContext context) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JupiterEngineExecutionContext execute(JupiterEngineExecutionContext context, DynamicTestExecutor dynamicTestExecutor) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void after(JupiterEngineExecutionContext context) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cleanUp(JupiterEngineExecutionContext context) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClassTemplateInvocationContext requiredInvocationContext() {
        return requireNonNull(this.invocationContext);
    }
}
