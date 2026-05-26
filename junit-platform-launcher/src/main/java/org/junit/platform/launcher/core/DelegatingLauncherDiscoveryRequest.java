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

import java.util.List;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.DiscoveryFilter;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.OutputDirectoryCreator;
import org.junit.platform.launcher.EngineFilter;
import org.junit.platform.launcher.LauncherDiscoveryListener;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.PostDiscoveryFilter;

/**
 * @since 1.13
 */
class DelegatingLauncherDiscoveryRequest implements LauncherDiscoveryRequest {

    private final LauncherDiscoveryRequest request;

    DelegatingLauncherDiscoveryRequest(LauncherDiscoveryRequest request) {
        this.request = request;
    }

    @Override
    public List<EngineFilter> getEngineFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PostDiscoveryFilter> getPostDiscoveryFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LauncherDiscoveryListener getDiscoveryListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends DiscoverySelector> List<T> getSelectorsByType(Class<T> selectorType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T extends DiscoveryFilter<?>> List<T> getFiltersByType(Class<T> filterType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConfigurationParameters getConfigurationParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("removal")
    @Override
    public org.junit.platform.engine.reporting.OutputDirectoryProvider getOutputDirectoryProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputDirectoryCreator getOutputDirectoryCreator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
