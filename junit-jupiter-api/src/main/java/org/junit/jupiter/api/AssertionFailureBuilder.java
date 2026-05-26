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

import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.apiguardian.api.API.Status.STABLE;
import static org.junit.jupiter.api.AssertionUtils.getCanonicalName;
import java.util.Arrays;
import java.util.function.Supplier;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.annotation.Contract;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.StringUtils;
import org.opentest4j.AssertionFailedError;

/**
 * Builder for {@link AssertionFailedError AssertionFailedErrors}.
 *
 * <p>Using this builder ensures consistency in how failure message are formatted
 * within JUnit Jupiter and for custom user-defined assertions.
 *
 * @since 5.9
 * @see AssertionFailedError
 */
@API(status = STABLE, since = "5.9")
public class AssertionFailureBuilder {

    private static final int DEFAULT_RETAIN_STACKTRACE_ELEMENTS = 1;

    @Nullable
    private Object message;

    @Nullable
    private Throwable cause;

    private boolean mismatch;

    @Nullable
    private Object expected;

    @Nullable
    private Object actual;

    @Nullable
    private String reason;

    private boolean includeValuesInMessage = true;

    @Nullable
    private Class<?> trimStackTraceTarget;

    private int retainStackTraceElements = DEFAULT_RETAIN_STACKTRACE_ELEMENTS;

    /**
     * Create a new {@code AssertionFailureBuilder}.
     */
    public static AssertionFailureBuilder assertionFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private AssertionFailureBuilder() {
    }

    /**
     * Set the user-defined message of the assertion.
     *
     * <p>The {@code message} may be passed as a {@link Supplier} or plain
     * {@link String}. If any other type is passed, it is converted to
     * {@code String} as per {@link StringUtils#nullSafeToString(Object)}.
     *
     * @param message the user-defined failure message; may be {@code null}
     * @return this builder for method chaining
     */
    public AssertionFailureBuilder message(@Nullable Object message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the reason why the assertion failed.
     *
     * @param reason the failure reason; may be {@code null}
     * @return this builder for method chaining
     */
    public AssertionFailureBuilder reason(@Nullable String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the cause of the assertion failure.
     *
     * @param cause the failure cause; may be {@code null}
     * @return this builder for method chaining
     */
    public AssertionFailureBuilder cause(@Nullable Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the expected value of the assertion.
     *
     * @param expected the expected value; may be {@code null}
     * @return this builder for method chaining
     */
    public AssertionFailureBuilder expected(@Nullable Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the actual value of the assertion.
     *
     * @param actual the actual value; may be {@code null}
     * @return this builder for method chaining
     */
    public AssertionFailureBuilder actual(@Nullable Object actual) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set whether to include the actual and expected values in the generated
     * failure message.
     *
     * @param includeValuesInMessage whether to include the actual and expected
     * values
     * @return this builder for method chaining
     */
    public AssertionFailureBuilder includeValuesInMessage(boolean includeValuesInMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set target to trim the stacktrace to.
     *
     * <p>Unless {@link #retainStackTraceElements(int)} is set all stacktrace
     * elements before the last element from {@code target} are trimmed.
     *
     * @param target class to trim from the stacktrace
     * @return this builder for method chaining
     */
    @API(status = EXPERIMENTAL, since = "6.1")
    public AssertionFailureBuilder trimStacktrace(@Nullable Class<?> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set depth to trim the stacktrace to. Defaults to
     * {@value #DEFAULT_RETAIN_STACKTRACE_ELEMENTS}.
     *
     * <p>If {@link #trimStacktrace(Class)} was set, all but
     * {@code retainStackTraceElements - 1} stacktrace elements before the last
     * element from {@code target} are removed. If
     * {@code retainStackTraceElements} is zero, all elements including those
     * from {@code target} are trimmed.
     *
     * @param retainStackTraceElements depth of trimming, must be non-negative
     * @return this builder for method chaining
     */
    @API(status = EXPERIMENTAL, since = "6.1")
    public AssertionFailureBuilder retainStackTraceElements(int retainStackTraceElements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the {@link AssertionFailedError AssertionFailedError} and throw it.
     *
     * @throws AssertionFailedError always
     */
    @Contract(" -> fail")
    public void buildAndThrow() throws AssertionFailedError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the {@link AssertionFailedError AssertionFailedError} without
     * throwing it.
     *
     * @return the built assertion failure
     */
    public AssertionFailedError build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void maybeTrimStackTrace(Throwable throwable) {
        if (trimStackTraceTarget == null) {
            return;
        }
        var pruneTargetClassName = trimStackTraceTarget.getName();
        var stackTrace = throwable.getStackTrace();
        int lastIndexOf = -1;
        for (int i = 0; i < stackTrace.length; i++) {
            var element = stackTrace[i];
            var className = element.getClassName();
            if (className.equals(pruneTargetClassName)) {
                lastIndexOf = i;
            }
        }
        if (lastIndexOf != -1) {
            int from = clamp0(lastIndexOf + 1 - retainStackTraceElements, stackTrace.length);
            var trimmed = Arrays.copyOfRange(stackTrace, from, stackTrace.length);
            throwable.setStackTrace(trimmed);
        }
    }

    private static int clamp0(int value, int max) {
        return Math.max(0, Math.min(value, max));
    }

    @Nullable
    private static String nullSafeGet(@Nullable Object messageOrSupplier) {
        if (messageOrSupplier == null) {
            return null;
        }
        if (messageOrSupplier instanceof Supplier<?> supplier) {
            Object message = supplier.get();
            return StringUtils.nullSafeToString(message);
        }
        return StringUtils.nullSafeToString(messageOrSupplier);
    }

    private static String buildPrefix(@Nullable String message) {
        return (StringUtils.isNotBlank(message) ? message + " ==> " : "");
    }

    private static String formatValues(@Nullable Object expected, @Nullable Object actual) {
        String expectedString = toString(expected);
        String actualString = toString(actual);
        if (expectedString.equals(actualString)) {
            return "expected: %s but was: %s".formatted(formatClassAndValue(expected, expectedString), formatClassAndValue(actual, actualString));
        }
        return "expected: <%s> but was: <%s>".formatted(expectedString, actualString);
    }

    private static String formatClassAndValue(@Nullable Object value, String valueString) {
        // If the value is null, return <null> instead of null<null>.
        if (value == null) {
            return "<null>";
        }
        String classAndHash = getClassName(value) + toHash(value);
        // if it's a class, there's no need to repeat the class name contained in the valueString.
        return (value instanceof Class ? "<" + classAndHash + ">" : classAndHash + "<" + valueString + ">");
    }

    private static String toString(@Nullable Object obj) {
        if (obj instanceof Class<?> clazz) {
            return getCanonicalName(clazz);
        }
        return StringUtils.nullSafeToString(obj);
    }

    private static String toHash(@Nullable Object obj) {
        return (obj == null ? "" : "@" + Integer.toHexString(System.identityHashCode(obj)));
    }

    private static String getClassName(@Nullable Object obj) {
        return (obj == null ? "null" : obj instanceof Class<?> clazz ? getCanonicalName(clazz) : obj.getClass().getName());
    }
}
