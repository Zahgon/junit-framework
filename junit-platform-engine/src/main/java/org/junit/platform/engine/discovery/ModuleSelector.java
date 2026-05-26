/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine.discovery;

import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.apiguardian.api.API.Status.STABLE;
import java.util.Objects;
import java.util.Optional;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.DiscoverySelectorIdentifier;

/**
 * A {@link DiscoverySelector} that selects a module name so that
 * {@link org.junit.platform.engine.TestEngine TestEngines} can discover
 * tests or containers based on modules.
 *
 * @since 1.1
 * @see DiscoverySelectors#selectModule(String)
 * @see DiscoverySelectors#selectModules(java.util.Set)
 */
@API(status = STABLE, since = "1.1")
public final class ModuleSelector implements DiscoverySelector {

    @Nullable
    private final Module module;

    private final String moduleName;

    ModuleSelector(Module module) {
        this.module = module;
        this.moduleName = module.getName();
    }

    ModuleSelector(String moduleName) {
        this.module = null;
        this.moduleName = moduleName;
    }

    /**
     * {@return the selected {@link Module}, if available}
     *
     * @since 6.1
     * @see DiscoverySelectors#selectModule(Module)
     */
    @API(status = EXPERIMENTAL, since = "6.1")
    public Optional<Module> getModule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the selected module name.
     */
    public String getModuleName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.3
     */
    @API(status = STABLE, since = "1.3")
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.3
     */
    @API(status = STABLE, since = "1.3")
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<DiscoverySelectorIdentifier> toIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The {@link DiscoverySelectorIdentifierParser} for {@link ModuleSelector
     * ModuleSelectors}.
     */
    @API(status = INTERNAL, since = "1.11")
    public static class IdentifierParser implements DiscoverySelectorIdentifierParser {

        private static final String PREFIX = "module";

        public IdentifierParser() {
        }

        @Override
        public String getPrefix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<ModuleSelector> parse(DiscoverySelectorIdentifier identifier, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
