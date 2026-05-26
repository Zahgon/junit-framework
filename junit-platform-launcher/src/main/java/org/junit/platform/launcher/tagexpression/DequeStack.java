/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.launcher.tagexpression;

import java.util.ArrayDeque;
import java.util.Deque;
import org.junit.platform.commons.util.Preconditions;

/**
 * @since 1.1
 */
class DequeStack<T> implements Stack<T> {

    private final Deque<T> deque = new ArrayDeque<>();

    @Override
    public void push(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T pop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
