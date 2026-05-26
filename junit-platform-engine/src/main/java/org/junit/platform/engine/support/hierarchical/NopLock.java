/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine.support.hierarchical;

import static java.util.Collections.emptyList;
import java.util.List;
import org.junit.platform.commons.util.ToStringBuilder;

/**
 * No-op {@link ResourceLock} implementation.
 *
 * @since 1.3
 */
class NopLock implements ResourceLock {

    static final ResourceLock INSTANCE = new NopLock();

    private NopLock() {
    }

    @Override
    public List<ExclusiveResource> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean tryAcquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResourceLock acquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void release() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isExclusive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
