/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine;

import java.util.Objects;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.ToStringBuilder;

/**
 * @since 1.13
 */
final class DefaultDiscoveryIssue implements DiscoveryIssue {

    private final Severity severity;

    private final String message;

    @Nullable
    private final TestSource source;

    @Nullable
    private final Throwable cause;

    DefaultDiscoveryIssue(Builder builder) {
        this.severity = builder.severity;
        this.message = builder.message;
        this.source = builder.source;
        this.cause = builder.cause;
    }

    @Override
    public Severity severity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String message() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TestSource> source() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Throwable> cause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Builder implements DiscoveryIssue.Builder {

        private final Severity severity;

        private final String message;

        @Nullable
        private TestSource source;

        @Nullable
        public Throwable cause;

        Builder(Severity severity, String message) {
            this.severity = severity;
            this.message = message;
        }

        @Override
        public Builder source(@Nullable TestSource source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder cause(@Nullable Throwable cause) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DiscoveryIssue build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
