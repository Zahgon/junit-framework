/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.config;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.jupiter.api.Constants.CLOSING_STORED_AUTO_CLOSEABLE_ENABLED_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_CLASSES_EXECUTION_MODE_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_DISPLAY_NAME_GENERATOR_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_EXECUTION_MODE_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_TEMP_DIR_CLEANUP_MODE_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_TEMP_DIR_DELETION_STRATEGY_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_TEMP_DIR_FACTORY_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_TEST_CLASS_INSTANCE_CONSTRUCTION_EXTENSION_CONTEXT_SCOPE_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_TEST_CLASS_ORDER_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_TEST_INSTANCE_LIFECYCLE_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.DEFAULT_TEST_METHOD_ORDER_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.EXTENSIONS_AUTODETECTION_ENABLED_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.EXTENSIONS_TIMEOUT_THREAD_DUMP_ENABLED_PROPERTY_NAME;
import static org.junit.jupiter.api.Constants.PARALLEL_EXECUTION_ENABLED_PROPERTY_NAME;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.Constants;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.TestInstantiationAwareExtension.ExtensionContextScope;
import org.junit.jupiter.api.io.CleanupMode;
import org.junit.jupiter.api.io.TempDirDeletionStrategy;
import org.junit.jupiter.api.io.TempDirFactory;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.platform.engine.OutputDirectoryCreator;

/**
 * Caching implementation of the {@link JupiterConfiguration} API.
 *
 * @since 5.4
 */
@API(status = INTERNAL, since = "5.4")
public class CachingJupiterConfiguration implements JupiterConfiguration {

    private final ConcurrentHashMap<String, Object> cache = new ConcurrentHashMap<>();

    private final JupiterConfiguration delegate;

    public CachingJupiterConfiguration(JupiterConfiguration delegate) {
        this.delegate = delegate;
    }

    @Override
    public Predicate<Class<? extends Extension>> getFilterForAutoDetectedExtensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<String> getRawConfigurationParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Optional<T> getRawConfigurationParameter(String key, Function<? super String, ? extends @Nullable T> transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isParallelExecutionEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isClosingStoredAutoCloseablesEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isExtensionAutoDetectionEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isThreadDumpOnTimeoutEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionMode getDefaultExecutionMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionMode getDefaultClassesExecutionMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TestInstance.Lifecycle getDefaultTestInstanceLifecycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Predicate<ExecutionCondition> getExecutionConditionFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DisplayNameGenerator getDefaultDisplayNameGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Optional<MethodOrderer> getDefaultTestMethodOrderer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Optional<ClassOrderer> getDefaultTestClassOrderer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CleanupMode getDefaultTempDirCleanupMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Supplier<TempDirFactory> getDefaultTempDirFactorySupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Supplier<TempDirDeletionStrategy> getDefaultTempDirDeletionStrategySupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExtensionContextScope getDefaultTestInstantiationExtensionContextScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OutputDirectoryCreator getOutputDirectoryCreator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
