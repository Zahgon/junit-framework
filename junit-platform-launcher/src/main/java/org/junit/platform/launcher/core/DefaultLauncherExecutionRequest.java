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

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.platform.engine.CancellationToken;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.LauncherExecutionRequest;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestPlan;

/**
 * @since 6.0
 */
final class DefaultLauncherExecutionRequest implements LauncherExecutionRequest {

    @Nullable
    private final LauncherDiscoveryRequest discoveryRequest;

    @Nullable
    private final TestPlan testPlan;

    private final List<? extends TestExecutionListener> executionListeners;

    private final CancellationToken cancellationToken;

    DefaultLauncherExecutionRequest(@Nullable LauncherDiscoveryRequest discoveryRequest, @Nullable TestPlan testPlan, Collection<? extends TestExecutionListener> executionListeners, CancellationToken cancellationToken) {
        this.discoveryRequest = discoveryRequest;
        this.testPlan = testPlan;
        this.executionListeners = List.copyOf(executionListeners);
        this.cancellationToken = cancellationToken;
    }

    @Override
    public Optional<LauncherDiscoveryRequest> getDiscoveryRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TestPlan> getTestPlan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<? extends TestExecutionListener> getAdditionalTestExecutionListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CancellationToken getCancellationToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
