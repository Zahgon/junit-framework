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

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.function.Executable;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.UnrecoverableExceptions;
import org.opentest4j.MultipleFailuresError;

/**
 * {@code AssertAll} is a collection of utility methods that support asserting
 * multiple conditions in tests at once.
 *
 * @since 5.0
 */
class AssertAll {

    private AssertAll() {
        /* no-op */
    }

    static void assertAll(Executable... executables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertAll(@Nullable String heading, Executable... executables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertAll(Collection<Executable> executables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertAll(@Nullable String heading, Collection<Executable> executables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertAll(Stream<Executable> executables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void assertAll(@Nullable String heading, Stream<Executable> executables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
