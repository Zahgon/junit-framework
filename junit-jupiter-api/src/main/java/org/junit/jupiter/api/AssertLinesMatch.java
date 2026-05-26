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

import static java.lang.String.join;
import static org.junit.jupiter.api.AssertionFailureBuilder.assertionFailure;
import static org.junit.platform.commons.util.Preconditions.condition;
import static org.junit.platform.commons.util.Preconditions.notNull;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.regex.PatternSyntaxException;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;

/**
 * {@code AssertLinesMatch} is a collection of utility methods that support asserting
 * lines of {@link String} equality or {@link java.util.regex.Pattern}-match in tests.
 *
 * @since 5.0
 */
class AssertLinesMatch {

    private AssertLinesMatch() {
        /* no-op */
    }

    private static final int MAX_SNIPPET_LENGTH = 21;

    static void assertLinesMatch(List<String> expectedLines, List<String> actualLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertLinesMatch(List<String> expectedLines, List<String> actualLines, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertLinesMatch(Stream<String> expectedLines, Stream<String> actualLines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertLinesMatch(Stream<String> expectedLines, Stream<String> actualLines, @Nullable String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ReferenceEquality")
    static void assertLinesMatch(Stream<String> expectedLines, Stream<String> actualLines, @Nullable Object messageOrSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ReferenceEquality")
    static void assertLinesMatch(List<String> expectedLines, List<String> actualLines, @Nullable Object messageOrSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private record LinesMatcher(List<String> expectedLines, List<String> actualLines, @Nullable Object messageOrSupplier) {

        void assertLinesMatch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void assertLinesMatchWithFastForward() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String snippet(String line) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void fail(String format, Object... args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static boolean isFastForwardLine(String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int parseFastForwardLimit(String fastForwardLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean matches(String expectedLine, String actualLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
