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

import static java.util.stream.Collectors.joining;
import static org.junit.jupiter.api.AssertionFailureBuilder.assertionFailure;
import java.util.Deque;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.UnrecoverableExceptions;
import org.opentest4j.AssertionFailedError;

/**
 * {@code AssertionUtils} is a collection of utility methods that are common to
 * all assertion implementations.
 *
 * @since 5.0
 */
class AssertionUtils {

    private AssertionUtils() {
        /* no-op */
    }

    static AssertionFailedError failure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AssertionFailedError failure(@Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AssertionFailedError failure(@Nullable String message, @Nullable Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AssertionFailedError failure(@Nullable Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AssertionFailedError failure(Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    static String nullSafeGet(@Nullable Supplier<@Nullable String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getCanonicalName(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String formatIndexes(@Nullable Deque<Integer> indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean floatsAreEqual(float value1, float value2, float delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertValidDelta(float delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertValidDelta(double delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean floatsAreEqual(float value1, float value2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean doublesAreEqual(double value1, double value2, double delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean doublesAreEqual(double value1, double value2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean objectsAreEqual(@Nullable Object obj1, @Nullable Object obj2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void failIllegalDelta(String delta) {
        throw failure("positive delta expected but was: <" + delta + ">");
    }
}
