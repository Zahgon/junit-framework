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

import static java.util.Objects.requireNonNull;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.platform.engine.TestExecutionResult.Status.SUCCESSFUL;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

@API(status = INTERNAL, since = "1.14")
public class TestFeedPrintingListener implements DetailsPrintingListener {

    private static final String INDENTATION = "\t";

    private static final String STATUS_SEPARATOR = " :: ";

    private final PrintWriter out;

    private final ColorPalette colorPalette;

    @Nullable
    private TestPlan testPlan;

    public TestFeedPrintingListener(PrintWriter out, ColorPalette colorPalette) {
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

    private String formatTestIdentifier(TestIdentifier testIdentifier) {
        return String.join(" > ", collectDisplayNames(testIdentifier.getUniqueIdObject()));
    }

    private void println(Style style, String message) {
        this.out.println(colorPalette.paint(style, message));
    }

    private List<String> collectDisplayNames(UniqueId uniqueId) {
        int size = uniqueId.getSegments().size();
        List<String> displayNames = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            displayNames.add(0, requireNonNull(testPlan).getTestIdentifier(uniqueId).getDisplayName());
            if (i < size - 1) {
                uniqueId = uniqueId.removeLastSegment();
            }
        }
        return displayNames;
    }

    private static String indented(String message) {
        return DetailsPrintingListener.indented(message, INDENTATION);
    }

    @Override
    public void listTests(TestPlan testPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean shouldPrint(TestIdentifier testIdentifier) {
        return testIdentifier.isTest();
    }
}
