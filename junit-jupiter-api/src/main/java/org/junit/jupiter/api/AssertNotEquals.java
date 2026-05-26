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
 * {@code AssertNotEquals} is a collection of utility methods that support asserting
 * inequality in objects and primitive values in tests.
 *
 * @since 5.0
 */
class AssertNotEquals {

    private AssertNotEquals() {
        /* no-op */
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(byte unexpected, byte actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(byte unexpected, byte actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(byte unexpected, byte actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(short unexpected, short actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(short unexpected, short actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(short unexpected, short actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(int unexpected, int actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(int unexpected, int actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(int unexpected, int actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(long unexpected, long actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(long unexpected, long actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(long unexpected, long actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(float unexpected, float actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(float unexpected, float actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(float unexpected, float actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(float unexpected, float actual, float delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(float unexpected, float actual, float delta, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(float unexpected, float actual, float delta, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(double unexpected, double actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(double unexpected, double actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(double unexpected, double actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(double unexpected, double actual, double delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(double unexpected, double actual, double delta, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(double unexpected, double actual, double delta, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(char unexpected, char actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(char unexpected, char actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 5.4
     */
    static void assertNotEquals(char unexpected, char actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertNotEquals(@Nullable Object unexpected, @Nullable Object actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertNotEquals(@Nullable Object unexpected, @Nullable Object actual, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertNotEquals(@Nullable Object unexpected, @Nullable Object actual, Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void failEqual(@Nullable Object actual, @Nullable Object messageOrSupplier) {
        //
        assertionFailure().message(//
        messageOrSupplier).reason(//
        "expected: not equal but was: <" + actual + ">").trimStacktrace(//
        Assertions.class).buildAndThrow();
    }
}
