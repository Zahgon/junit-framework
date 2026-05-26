/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.extension;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.platform.commons.util.ToStringBuilder;

/**
 * Default implementation of {@link RepetitionInfo}.
 */
record DefaultRepetitionInfo(int currentRepetition, int totalRepetitions, AtomicInteger failureCount, int failureThreshold) implements RepetitionInfo {

    @Override
    public int getCurrentRepetition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTotalRepetitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getFailureCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getFailureThreshold() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
