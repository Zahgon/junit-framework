/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.commons.io;

import java.net.URI;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.annotation.Contract;

/**
 * Default implementation of {@link Resource}.
 *
 * @since 1.14
 */
record DefaultResource(String name, URI uri) implements Resource {

    DefaultResource {
        checkNotNull(name, "name");
        checkNotNull(uri, "uri");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public URI getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Cannot use Preconditions due to package cycle
    @Contract("null, _ -> fail; !null, _ -> param1")
    private static <T> void checkNotNull(@Nullable T input, String title) {
        if (input == null) {
            throw new PreconditionViolationException(title + " must not be null");
        }
    }
}
