/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.api;

import static org.junit.jupiter.api.AssertionFailureBuilder.assertionFailure;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.annotation.Contract;

/**
 * {@code AssertFalse} is a collection of utility methods that support asserting
 * {@code false} in tests.
 *
 * @since 5.0
 */
class AssertFalse {

    private AssertFalse() {
        /* no-op */
    }

    @Contract("true -> fail")
    static void assertFalse(boolean condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Contract("true, _ -> fail")
    static void assertFalse(boolean condition, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Contract("true, _ -> fail")
    static void assertFalse(boolean condition, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertFalse(BooleanSupplier booleanSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertFalse(BooleanSupplier booleanSupplier, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertFalse(BooleanSupplier booleanSupplier, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void failNotFalse(@Nullable Object messageOrSupplier) {
        //
        assertionFailure().message(//
        messageOrSupplier).expected(//
        false).actual(//
        true).trimStacktrace(//
        Assertions.class).buildAndThrow();
    }
}
