/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.console.output;

import static org.apiguardian.api.API.Status.INTERNAL;
import java.io.PrintWriter;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.reporting.FileEntry;
import org.junit.platform.engine.reporting.ReportEntry;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

/**
 * @since 1.0
 */
@API(status = INTERNAL, since = "1.14")
public class FlatPrintingListener implements DetailsPrintingListener {

    static final String INDENTATION = "             ";

    private final PrintWriter out;

    private final ColorPalette colorPalette;

    public FlatPrintingListener(PrintWriter out, ColorPalette colorPalette) {
        this.out = out;
        this.colorPalette = colorPalette;
    }

    @Override
    public void testPlanExecutionStarted(TestPlan testPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void testPlanExecutionFinished(TestPlan testPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dynamicTestRegistered(TestIdentifier testIdentifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionSkipped(TestIdentifier testIdentifier, String reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionStarted(TestIdentifier testIdentifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void executionFinished(TestIdentifier testIdentifier, TestExecutionResult testExecutionResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reportingEntryPublished(TestIdentifier testIdentifier, ReportEntry entry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fileEntryPublished(TestIdentifier testIdentifier, FileEntry file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void printlnTestDescriptor(Style style, String message, TestIdentifier testIdentifier) {
        println(style, "%-10s   %s (%s)", message, testIdentifier.getDisplayName(), testIdentifier.getUniqueId());
    }

    private void printlnException(Style style, Throwable throwable) {
        printlnMessage(style, "Exception", ExceptionUtils.readStackTrace(throwable));
    }

    private void printlnMessage(Style style, String message, String detail) {
        println(style, INDENTATION + "=> " + message + ": %s", indented(detail));
    }

    private void println(Style style, String format, Object... args) {
        this.out.println(colorPalette.paint(style, format.formatted(args)));
    }

    /**
     * Indent the given message if it is a multi-line string.
     *
     * <p>{@link #INDENTATION} is used to prefix the start of each new line
     * except the first one.
     *
     * @param message the message to indent
     * @return indented message
     */
    private static String indented(String message) {
        return DetailsPrintingListener.indented(message, INDENTATION);
    }

    @Override
    public void listTests(TestPlan testPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
