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

import static java.util.Collections.unmodifiableList;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.InvocationInterceptor.Invocation;
import org.junit.jupiter.api.extension.ReflectiveInvocationContext;
import org.junit.jupiter.engine.support.MethodReflectionUtils;

class MethodInvocation<T extends @Nullable Object> implements Invocation<T>, ReflectiveInvocationContext<Method> {

    private final Method method;

    private final Optional<Object> target;

    @Nullable
    private final Object[] arguments;

    MethodInvocation(Method method, Optional<Object> target, @Nullable Object[] arguments) {
        this.method = method;
        this.target = target;
        this.arguments = arguments;
    }

    @Override
    public Class<?> getTargetClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Object> getTarget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method getExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Object> getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "unchecked", "NullAway" })
    public T proceed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
