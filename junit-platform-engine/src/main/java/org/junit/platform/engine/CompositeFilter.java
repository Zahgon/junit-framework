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

import static java.util.stream.Collectors.joining;
import static org.junit.platform.engine.FilterResult.included;
import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;
import org.junit.platform.commons.util.Preconditions;

/**
 * Combines a collection of {@link Filter Filters} into a new filter that will
 * include elements if and only if all of the filters in the specified collection
 * include it.
 *
 * @since 1.0
 */
class CompositeFilter<T> implements Filter<T> {

    @SuppressWarnings("rawtypes")
    private static final Filter ALWAYS_INCLUDED_FILTER = new Filter() {

        @Override
        public FilterResult apply(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Predicate toPredicate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private static final FilterResult ALWAYS_INCLUDED_RESULT = included("Always included");

    private static final FilterResult INCLUDED_BY_ALL_FILTERS = included("Element was included by all filters.");

    @SuppressWarnings("unchecked")
    static <T> Filter<T> alwaysIncluded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Collection<Filter<T>> filters;

    CompositeFilter(Collection<? extends Filter<T>> filters) {
        this.filters = new ArrayList<>(Preconditions.notEmpty(filters, "filters must not be empty"));
    }

    @Override
    public FilterResult apply(T element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Predicate<T> toPredicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
