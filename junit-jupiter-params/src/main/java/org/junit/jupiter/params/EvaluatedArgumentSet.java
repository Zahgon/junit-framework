/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.params;

import java.util.Arrays;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.Arguments.ArgumentSet;
import org.junit.platform.commons.util.Preconditions;

/**
 * Encapsulates the evaluation of an {@link Arguments} instance (so it happens
 * only once) and access to the resulting argument values.
 *
 * <p>The provided accessor methods are focused on the different use cases and
 * make it less error-prone to access the argument values.
 *
 * @since 5.13
 */
class EvaluatedArgumentSet {

    static EvaluatedArgumentSet allOf(Arguments arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static EvaluatedArgumentSet of(Arguments arguments, IntUnaryOperator consumedLengthComputer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static EvaluatedArgumentSet create(@Nullable Object[] all, @Nullable Object[] consumed, Arguments arguments) {
        return new EvaluatedArgumentSet(all, consumed, determineName(arguments));
    }

    @Nullable
    private final Object[] all;

    @Nullable
    private final Object[] consumed;

    private final Optional<String> name;

    private EvaluatedArgumentSet(@Nullable Object[] all, @Nullable Object[] consumed, Optional<String> name) {
        this.all = all;
        this.consumed = consumed;
        this.name = name;
    }

    int getTotalLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    Object[] getAllPayloads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int getConsumedLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    Object[] getConsumedArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    Object[] getConsumedPayloads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    Object getConsumedPayload(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<String> getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private static Object[] dropSurplus(@Nullable Object[] arguments, int newLength) {
        Preconditions.condition(newLength <= arguments.length, () -> "New length %d must be less than or equal to the total length %d".formatted(newLength, arguments.length));
        return arguments.length > newLength ? Arrays.copyOf(arguments, newLength) : arguments;
    }

    private static Optional<String> determineName(Arguments arguments) {
        if (arguments instanceof ArgumentSet set) {
            return Optional.of(set.getName());
        }
        return Optional.empty();
    }

    @Nullable
    private static Object[] extractFromNamed(@Nullable Object[] arguments, Function<Named<?>, @Nullable Object> mapper) {
        return //
        Arrays.stream(arguments).map(//
        argument -> extractFromNamed(argument, mapper)).toArray();
    }

    @Nullable
    private static Object extractFromNamed(@Nullable Object argument, Function<Named<?>, @Nullable Object> mapper) {
        return argument instanceof Named<?> named ? mapper.apply(named) : argument;
    }
}
