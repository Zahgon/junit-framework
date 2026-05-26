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

import java.util.concurrent.ForkJoinPool;
import java.util.function.Predicate;

/**
 * @since 1.3
 */
class DefaultParallelExecutionConfiguration implements ParallelExecutionConfiguration {

    private final int parallelism;

    private final int minimumRunnable;

    private final int maxPoolSize;

    private final int corePoolSize;

    private final int keepAliveSeconds;

    private final Predicate<? super ForkJoinPool> saturate;

    DefaultParallelExecutionConfiguration(int parallelism, int minimumRunnable, int maxPoolSize, int corePoolSize, int keepAliveSeconds, Predicate<? super ForkJoinPool> saturate) {
        this.parallelism = parallelism;
        this.minimumRunnable = minimumRunnable;
        this.maxPoolSize = maxPoolSize;
        this.corePoolSize = corePoolSize;
        this.keepAliveSeconds = keepAliveSeconds;
        this.saturate = saturate;
    }

    @Override
    public int getParallelism() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMinimumRunnable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxPoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getCorePoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getKeepAliveSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Predicate<? super ForkJoinPool> getSaturatePredicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
