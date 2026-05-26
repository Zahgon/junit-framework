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

import static org.junit.platform.commons.util.CollectionUtils.getOnlyElement;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.locks.Lock;
import org.junit.platform.commons.util.ToStringBuilder;

/**
 * @since 1.3
 */
class SingleLock implements ResourceLock {

    private final List<ExclusiveResource> resources;

    private final Lock lock;

    SingleLock(ExclusiveResource resource, Lock lock) {
        this.resources = List.of(resource);
        this.lock = lock;
    }

    @Override
    public List<ExclusiveResource> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // for tests only
    Lock getLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean tryAcquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResourceLock acquire() throws InterruptedException {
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

    private class SingleLockManagedBlocker implements ForkJoinPool.ManagedBlocker {

        private volatile boolean acquired;

        @Override
        public boolean block() throws InterruptedException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isReleasable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
