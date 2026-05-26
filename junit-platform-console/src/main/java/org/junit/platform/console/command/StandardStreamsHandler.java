/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.console.command;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.JUnitException;

class StandardStreamsHandler implements AutoCloseable {

    @Nullable
    private PrintStream stdout;

    @Nullable
    private PrintStream stderr;

    StandardStreamsHandler() {
    }

    /**
     * Redirect standard output (stdout) and standard error (stderr) to the specified
     * file paths.
     *
     * <p>If the paths are the same, both streams are redirected to the same file.
     *
     * <p>The default charset is used for writing to the files.
     *
     * @param stdoutPath the file path for standard output, or {@code null} to
     * indicate no redirection
     * @param stderrPath the file path for standard error, or {@code null} to
     * indicate no redirection
     */
    public void redirectStandardStreams(@Nullable Path stdoutPath, @Nullable Path stderrPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isSameFile(@Nullable Path path1, @Nullable Path path2) {
        if (path1 == null || path2 == null) {
            return false;
        }
        return path1.normalize().toAbsolutePath().equals(path2.normalize().toAbsolutePath());
    }
}
