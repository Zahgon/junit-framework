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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.launcher.LauncherDiscoveryListener;
import org.junit.platform.launcher.LauncherSessionListener;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.listeners.discovery.LauncherDiscoveryListeners;
import org.junit.platform.launcher.listeners.session.LauncherSessionListeners;

class ListenerRegistry<T> {

    private final Function<List<T>, T> compositeListenerFactory;

    static ListenerRegistry<LauncherSessionListener> forLauncherSessionListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ListenerRegistry<LauncherDiscoveryListener> forLauncherDiscoveryListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ListenerRegistry<TestExecutionListener> forTestExecutionListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ListenerRegistry<EngineExecutionListener> forEngineExecutionListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> ListenerRegistry<T> create(Function<List<T>, T> compositeListenerFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> ListenerRegistry<T> copyOf(ListenerRegistry<T> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final ArrayList<T> listeners = new ArrayList<>();

    private ListenerRegistry(Function<List<T>, T> compositeListenerFactory) {
        this.compositeListenerFactory = compositeListenerFactory;
    }

    ListenerRegistry<T> add(T listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    @SuppressWarnings("varargs")
    final ListenerRegistry<T> addAll(T... listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ListenerRegistry<T> addAll(Collection<? extends T> listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    T getCompositeListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<T> getListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
