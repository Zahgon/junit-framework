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

import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.StringUtils;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.reporting.FileEntry;
import org.junit.platform.engine.reporting.ReportEntry;
import org.junit.platform.launcher.TestIdentifier;

/**
 * @since 1.0
 */
class TreeNode {

    private final String caption;

    private final long creation;

    long duration;

    @Nullable
    private String reason;

    @Nullable
    private TestIdentifier identifier;

    @Nullable
    private TestExecutionResult result;

    final Queue<ReportEntry> reports = new ConcurrentLinkedQueue<>();

    final Queue<FileEntry> files = new ConcurrentLinkedQueue<>();

    final Queue<TreeNode> children = new ConcurrentLinkedQueue<>();

    boolean visible;

    TreeNode(String caption) {
        this.caption = caption;
        this.creation = System.currentTimeMillis();
        this.visible = false;
    }

    TreeNode(TestIdentifier identifier) {
        this(createCaption(identifier.getDisplayName()));
        this.identifier = identifier;
        this.visible = true;
    }

    TreeNode(TestIdentifier identifier, String reason) {
        this(identifier);
        this.reason = reason;
    }

    TreeNode addChild(TreeNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TreeNode addReportEntry(ReportEntry reportEntry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TreeNode addFileEntry(FileEntry file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TreeNode setResult(TestExecutionResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String caption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<String> reason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<TestExecutionResult> result() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<TestIdentifier> identifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("DataFlowIssue")
    static String createCaption(String displayName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
