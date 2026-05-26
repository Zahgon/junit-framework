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

import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.LauncherExecutionRequest;
import org.junit.platform.launcher.LauncherInterceptor;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestPlan;

/**
 * @since 1.10
 */
class InterceptingLauncher extends DelegatingLauncher {

    private final LauncherInterceptor interceptor;

    InterceptingLauncher(Launcher delegate, LauncherInterceptor interceptor) {
        super(delegate);
        this.interceptor = interceptor;
    }

    @Override
    public TestPlan discover(LauncherDiscoveryRequest discoveryRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void execute(LauncherDiscoveryRequest discoveryRequest, TestExecutionListener... listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void execute(TestPlan testPlan, TestExecutionListener... listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void execute(LauncherExecutionRequest executionRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
