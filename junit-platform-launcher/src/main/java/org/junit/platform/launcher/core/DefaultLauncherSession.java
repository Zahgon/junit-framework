/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.launcher.core;

import static org.junit.platform.engine.support.store.NamespacedHierarchicalStore.CloseAction.closeAutoCloseables;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.engine.support.store.Namespace;
import org.junit.platform.engine.support.store.NamespacedHierarchicalStore;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryListener;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.LauncherExecutionRequest;
import org.junit.platform.launcher.LauncherInterceptor;
import org.junit.platform.launcher.LauncherSession;
import org.junit.platform.launcher.LauncherSessionListener;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestPlan;

/**
 * @since 1.8
 */
class DefaultLauncherSession implements LauncherSession {

    private static final LauncherInterceptor NOOP_INTERCEPTOR = new LauncherInterceptor() {

        @Override
        public <T> T intercept(Invocation<T> invocation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private final NamespacedHierarchicalStore<Namespace> store = new NamespacedHierarchicalStore<>(null, closeAutoCloseables());

    private final LauncherInterceptor interceptor;

    private final LauncherSessionListener listener;

    private final DelegatingLauncher launcher;

    //
    DefaultLauncherSession(//
    List<LauncherInterceptor> interceptors, //
    Supplier<LauncherSessionListener> listenerSupplier, //
    Function<NamespacedHierarchicalStore<Namespace>, Launcher> launcherFactory) {
        interceptor = composite(interceptors);
        Launcher launcher;
        if (interceptor == NOOP_INTERCEPTOR) {
            this.listener = listenerSupplier.get();
            launcher = launcherFactory.apply(this.store);
        } else {
            this.listener = interceptor.intercept(listenerSupplier::get);
            launcher = new InterceptingLauncher(interceptor.intercept(() -> launcherFactory.apply(this.store)), interceptor);
        }
        this.launcher = new DelegatingLauncher(launcher);
        listener.launcherSessionOpened(this);
    }

    @Override
    public Launcher getLauncher() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    LauncherSessionListener getListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NamespacedHierarchicalStore<Namespace> getStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ClosedLauncher implements Launcher {

        static final ClosedLauncher INSTANCE = new ClosedLauncher();

        private ClosedLauncher() {
        }

        @Override
        public void registerLauncherDiscoveryListeners(LauncherDiscoveryListener... listeners) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void registerTestExecutionListeners(TestExecutionListener... listeners) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TestPlan discover(LauncherDiscoveryRequest launcherDiscoveryRequest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void execute(LauncherDiscoveryRequest launcherDiscoveryRequest, TestExecutionListener... listeners) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void execute(TestPlan testPlan, TestExecutionListener... listeners) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void execute(LauncherExecutionRequest launcherExecutionRequest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static LauncherInterceptor composite(List<LauncherInterceptor> interceptors) {
        if (interceptors.isEmpty()) {
            return NOOP_INTERCEPTOR;
        }
        return //
        interceptors.stream().skip(//
        1).reduce(interceptors.get(0), (a, b) -> new LauncherInterceptor() {

            @Override
            public void close() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public <T> T intercept(Invocation<T> invocation) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }
}
