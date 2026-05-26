/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine.support.store;

import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.Preconditions;

/**
 * A {@code Namespace} is used to provide a <em>scope</em> for data saved by
 * extensions within a {@link NamespacedHierarchicalStore}.
 *
 * <p>Storing data in custom namespaces allows extensions to avoid accidentally
 * mixing data between extensions or across different invocations within the
 * lifecycle of a single extension.
 */
@API(status = EXPERIMENTAL, since = "6.0")
public final class Namespace {

    /**
     * The default, global namespace which allows access to stored data from
     * all extensions.
     */
    public static final Namespace GLOBAL = Namespace.create(new Object());

    /**
     * Create a namespace which restricts access to data to all extensions
     * which use the same sequence of {@code parts} for creating a namespace.
     *
     * <p>The order of the {@code parts} is significant.
     *
     * <p>Internally the {@code parts} are compared using {@link Object#equals(Object)}.
     */
    public static Namespace create(Object... parts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a namespace which restricts access to data to all extensions
     * which use the same sequence of {@code objects} for creating a namespace.
     *
     * <p>The order of the {@code objects} is significant.
     *
     * <p>Internally the {@code objects} are compared using {@link Object#equals(Object)}.
     */
    public static Namespace create(List<Object> objects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final List<Object> parts;

    private Namespace(List<Object> parts) {
        this.parts = List.copyOf(parts);
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new namespace by appending the supplied {@code parts} to the
     * existing sequence of parts in this namespace.
     *
     * @return new namespace; never {@code null}
     */
    public Namespace append(Object... parts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
