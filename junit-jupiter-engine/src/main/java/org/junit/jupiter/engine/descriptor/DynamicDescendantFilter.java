/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.descriptor;

import static org.apiguardian.api.API.Status.INTERNAL;
import java.util.HashSet;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.UnaryOperator;
import org.apiguardian.api.API;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.UniqueId;

/**
 * Filter for dynamic descendants of {@link TestDescriptor TestDescriptors} that
 * implement {@link Filterable}.
 *
 * @since 5.1
 * @see Filterable
 */
@API(status = INTERNAL, since = "5.1")
public class DynamicDescendantFilter implements BiPredicate<UniqueId, Integer> {

    private final Set<UniqueId> allowedUniqueIds = new HashSet<>();

    private final Set<Integer> allowedIndices = new HashSet<>();

    private Mode mode = Mode.EXPLICIT;

    public void allowUniqueIdPrefix(UniqueId uniqueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void allowIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void allowIndex(Set<Integer> indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void allowAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean test(UniqueId uniqueId, Integer index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isEverythingAllowed() {
        return allowedUniqueIds.isEmpty() && allowedIndices.isEmpty();
    }

    private boolean isUniqueIdAllowed(UniqueId uniqueId) {
        return allowedUniqueIds.stream().anyMatch(allowedUniqueId -> isPrefixOrViceVersa(uniqueId, allowedUniqueId));
    }

    private boolean isPrefixOrViceVersa(UniqueId currentUniqueId, UniqueId allowedUniqueId) {
        return allowedUniqueId.hasPrefix(currentUniqueId) || currentUniqueId.hasPrefix(allowedUniqueId);
    }

    public DynamicDescendantFilter withoutIndexFiltering() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private enum Mode {

        EXPLICIT, ALLOW_ALL
    }

    public DynamicDescendantFilter copy(UnaryOperator<UniqueId> uniqueIdTransformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected DynamicDescendantFilter configure(UnaryOperator<UniqueId> uniqueIdTransformer, DynamicDescendantFilter copy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class WithoutIndexFiltering extends DynamicDescendantFilter {

        @Override
        public boolean test(UniqueId uniqueId, Integer index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DynamicDescendantFilter withoutIndexFiltering() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DynamicDescendantFilter copy(UnaryOperator<UniqueId> uniqueIdTransformer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
