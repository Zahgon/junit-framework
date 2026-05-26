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

import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.reporting.FileEntry;
import org.junit.platform.engine.reporting.ReportEntry;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

/**
 * An {@code ExecutionListenerAdapter} adapts a {@link TestPlan} and a corresponding
 * {@link TestExecutionListener} to the {@link EngineExecutionListener} API.
 *
 * @since 1.0
 */
class ExecutionListenerAdapter implements EngineExecutionListener {

    private final TestPlan testPlan;

    private final TestExecutionListener testExecutionListener;

    ExecutionListenerAdapter(TestPlan testPlan, TestExecutionListener testExecutionListener) {
        this.testPlan = testPlan;
        this.testExecutionListener = testExecutionListener;
    }

    @Override
    public void dynamicTestRegistered(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionStarted(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionSkipped(TestDescriptor testDescriptor, String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionFinished(TestDescriptor testDescriptor, TestExecutionResult testExecutionResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reportingEntryPublished(TestDescriptor testDescriptor, ReportEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fileEntryPublished(TestDescriptor testDescriptor, FileEntry file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TestIdentifier getTestIdentifier(TestDescriptor testDescriptor) {
        return this.testPlan.getTestIdentifier(testDescriptor.getUniqueId());
    }
}
