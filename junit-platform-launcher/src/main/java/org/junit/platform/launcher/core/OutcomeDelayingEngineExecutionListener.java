/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.launcher.core;

import static java.util.Objects.requireNonNull;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestExecutionResult;

/**
 * Delays reporting of engine skipped/finished events so that exceptions thrown
 * by engines can be reported to listeners.
 *
 * @since 1.6
 */
class OutcomeDelayingEngineExecutionListener extends DelegatingEngineExecutionListener {

    private final TestDescriptor engineDescriptor;

    private volatile boolean engineStarted;

    @Nullable
    private volatile Outcome outcome;

    @Nullable
    private volatile String skipReason;

    @Nullable
    private volatile TestExecutionResult executionResult;

    OutcomeDelayingEngineExecutionListener(EngineExecutionListener delegate, TestDescriptor engineDescriptor) {
        super(delegate);
        this.engineDescriptor = engineDescriptor;
    }

    @Override
    public void executionSkipped(TestDescriptor testDescriptor, String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionStarted(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionFinished(TestDescriptor testDescriptor, TestExecutionResult executionResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void reportEngineOutcome() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void reportEngineStartIfNecessary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void reportEngineFailure(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private enum Outcome {

        SKIPPED, FINISHED
    }
}
