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

import static java.util.Collections.emptyList;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestInstances;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.LauncherStoreFacade;
import org.junit.jupiter.engine.extension.ExtensionRegistry;
import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.support.hierarchical.Node;

class DynamicExtensionContext extends AbstractExtensionContext<DynamicNodeTestDescriptor> {

    DynamicExtensionContext(ExtensionContext parent, EngineExecutionListener engineExecutionListener, DynamicNodeTestDescriptor testDescriptor, JupiterConfiguration configuration, ExtensionRegistry extensionRegistry, LauncherStoreFacade launcherStoreFacade) {
        super(parent, engineExecutionListener, testDescriptor, configuration, extensionRegistry, launcherStoreFacade);
    }

    @Override
    public Optional<AnnotatedElement> getElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Class<?>> getTestClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Class<?>> getEnclosingTestClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TestInstance.Lifecycle> getTestInstanceLifecycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Object> getTestInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TestInstances> getTestInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Method> getTestMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Throwable> getExecutionException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Node.ExecutionMode getPlatformExecutionMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
