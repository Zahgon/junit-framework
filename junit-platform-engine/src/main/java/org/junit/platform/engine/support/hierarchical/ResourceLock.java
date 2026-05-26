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

import static org.apiguardian.api.API.Status.EXPERIMENTAL;
import static org.apiguardian.api.API.Status.STABLE;
import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;

/**
 * A lock for a one or more resources.
 *
 * @since 1.3
 * @see HierarchicalTestExecutorService.TestTask#getResourceLock()
 */
@API(status = STABLE, since = "1.10")
public interface ResourceLock extends AutoCloseable {

    /**
     * Try to acquire this resource lock, without blocking.
     *
     * @return {@code true} if the lock was acquired and {@code false} otherwise
     * @since 6.1
     */
    @API(status = EXPERIMENTAL, since = "6.1")
    default boolean tryAcquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Acquire this resource lock, potentially blocking.
     *
     * @return this lock so it can easily be used in a try-with-resources
     * statement.
     * @throws InterruptedException if the calling thread is interrupted
     * while waiting to acquire this lock
     */
    ResourceLock acquire() throws InterruptedException;

    /**
     * Release this resource lock.
     */
    void release();

    @Override
    default void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@return the exclusive resources this lock represents}
     */
    List<ExclusiveResource> getResources();

    /**
     * {@return whether this lock requires exclusiveness}
     */
    boolean isExclusive();

    /**
     * {@return whether the given lock is compatible with this lock}
     * @param other the other lock to check for compatibility
     */
    default boolean isCompatible(ResourceLock other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
