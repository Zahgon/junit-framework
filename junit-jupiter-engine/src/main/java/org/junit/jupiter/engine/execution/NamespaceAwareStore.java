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

import static org.apiguardian.api.API.Status.INTERNAL;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.ExtensionContext.Store;
import org.junit.jupiter.api.extension.ExtensionContextException;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.engine.support.store.Namespace;
import org.junit.platform.engine.support.store.NamespacedHierarchicalStore;
import org.junit.platform.engine.support.store.NamespacedHierarchicalStoreException;

/**
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public class NamespaceAwareStore implements Store {

    private final NamespacedHierarchicalStore<Namespace> valuesStore;

    private final Namespace namespace;

    public NamespaceAwareStore(NamespacedHierarchicalStore<Namespace> valuesStore, Namespace namespace) {
        this.valuesStore = valuesStore;
        this.namespace = namespace;
    }

    @Override
    @Nullable
    public Object get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public <T> T get(Object key, Class<T> requiredType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("deprecation")
    @Override
    @Nullable
    public <K, V extends @Nullable Object> Object getOrComputeIfAbsent(K key, Function<? super K, ? extends V> defaultCreator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("deprecation")
    @Override
    @Nullable
    public <K, V extends @Nullable Object> V getOrComputeIfAbsent(K key, Function<? super K, ? extends V> defaultCreator, Class<V> requiredType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> Object computeIfAbsent(K key, Function<? super K, ? extends V> defaultCreator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> V computeIfAbsent(K key, Function<? super K, ? extends V> defaultCreator, Class<V> requiredType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(Object key, @Nullable Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Object remove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public <T> T remove(Object key, Class<T> requiredType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T extends @Nullable Object> T accessStore(Supplier<T> action) {
        try {
            return action.get();
        } catch (NamespacedHierarchicalStoreException e) {
            throw new ExtensionContextException(e.getMessage(), e);
        }
    }
}
