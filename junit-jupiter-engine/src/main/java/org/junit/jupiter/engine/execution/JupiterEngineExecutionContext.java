/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.execution;

import static java.util.Objects.requireNonNull;
import static org.apiguardian.api.API.Status.INTERNAL;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.extension.MutableExtensionRegistry;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.support.hierarchical.EngineExecutionContext;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;

/**
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public class JupiterEngineExecutionContext implements EngineExecutionContext {

    private final State state;

    // The following is not "cloneable" State.
    private boolean beforeAllCallbacksExecuted = false;

    private boolean beforeAllMethodsExecuted = false;

    public JupiterEngineExecutionContext(EngineExecutionListener executionListener, JupiterConfiguration configuration, LauncherStoreFacade launcherStoreFacade) {
        this(new State(executionListener, configuration, launcherStoreFacade));
    }

    private JupiterEngineExecutionContext(State state) {
        this.state = state;
    }

    public void close() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EngineExecutionListener getExecutionListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JupiterConfiguration getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LauncherStoreFacade getLauncherStoreFacade() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestInstancesProvider getTestInstancesProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MutableExtensionRegistry getExtensionRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExtensionContext getExtensionContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ThrowableCollector getThrowableCollector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Track that an attempt was made to execute {@code BeforeAllCallback} extensions.
     *
     * @since 5.3
     */
    public void beforeAllCallbacksExecuted(boolean beforeAllCallbacksExecuted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return {@code true} if an attempt was made to execute {@code BeforeAllCallback}
     * extensions
     * @since 5.3
     */
    public boolean beforeAllCallbacksExecuted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Track that an attempt was made to execute {@code @BeforeAll} methods.
     */
    public void beforeAllMethodsExecuted(boolean beforeAllMethodsExecuted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return {@code true} if an attempt was made to execute {@code @BeforeAll}
     * methods
     */
    public boolean beforeAllMethodsExecuted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Builder extend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class State implements Cloneable {

        final EngineExecutionListener executionListener;

        final JupiterConfiguration configuration;

        final LauncherStoreFacade launcherStoreFacade;

        @Nullable
        TestInstancesProvider testInstancesProvider;

        @Nullable
        MutableExtensionRegistry extensionRegistry;

        @Nullable
        ExtensionContext extensionContext;

        @Nullable
        ThrowableCollector throwableCollector;

        State(EngineExecutionListener executionListener, JupiterConfiguration configuration, LauncherStoreFacade launcherStoreFacade) {
            this.executionListener = executionListener;
            this.configuration = configuration;
            this.launcherStoreFacade = launcherStoreFacade;
        }

        @Override
        public State clone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Builder {

        private State originalState;

        @Nullable
        private State newState = null;

        private Builder(State originalState) {
            this.originalState = originalState;
        }

        public Builder withTestInstancesProvider(TestInstancesProvider testInstancesProvider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExtensionRegistry(MutableExtensionRegistry extensionRegistry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withExtensionContext(ExtensionContext extensionContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withThrowableCollector(ThrowableCollector throwableCollector) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JupiterEngineExecutionContext build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private State newState() {
            if (newState == null) {
                this.newState = originalState.clone();
            }
            return newState;
        }
    }
}
