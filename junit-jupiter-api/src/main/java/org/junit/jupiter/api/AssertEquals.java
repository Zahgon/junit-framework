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
import static org.junit.jupiter.api.AssertionUtils.doublesAreEqual;
import static org.junit.jupiter.api.AssertionUtils.floatsAreEqual;
import static org.junit.jupiter.api.AssertionUtils.objectsAreEqual;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;

/**
 * {@code AssertEquals} is a collection of utility methods that support asserting
 * equality on objects and primitives in tests.
 *
 * @since 5.0
 */
class AssertEquals {

    private AssertEquals() {
        /* no-op */
    }

    static void assertEquals(byte expected, byte actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(byte expected, byte actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(byte expected, byte actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(char expected, char actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(char expected, char actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(char expected, char actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(double expected, double actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(double expected, double actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(double expected, double actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(double expected, double actual, double delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(double expected, double actual, double delta, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(double expected, double actual, double delta, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(float expected, float actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(float expected, float actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(float expected, float actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(float expected, float actual, float delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(float expected, float actual, float delta, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(float expected, float actual, float delta, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(short expected, short actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(short expected, short actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(short expected, short actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(int expected, int actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(int expected, int actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(int expected, int actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(long expected, long actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(long expected, long actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(long expected, long actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(@Nullable Object expected, @Nullable Object actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(@Nullable Object expected, @Nullable Object actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertEquals(@Nullable Object expected, @Nullable Object actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void failNotEqual(@Nullable Object expected, @Nullable Object actual, @Nullable Object messageOrSupplier) {
        //
        assertionFailure().message(//
        messageOrSupplier).expected(//
        expected).actual(//
        actual).trimStacktrace(//
        Assertions.class).buildAndThrow();
    }
}
