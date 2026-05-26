/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.console.options;

import static org.apiguardian.api.API.Status.INTERNAL;
import java.nio.file.Path;
import java.util.Locale;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.console.output.Theme;

/**
 * @since 1.10
 */
@API(status = INTERNAL, since = "1.10")
public class TestConsoleOutputOptions {

    static final String DEFAULT_DETAILS_NAME = "tree";

    public static final Details DEFAULT_DETAILS = Details.valueOf(DEFAULT_DETAILS_NAME.toUpperCase(Locale.ROOT));

    static final Theme DEFAULT_THEME = Theme.valueOf(ConsoleUtils.charset());

    private boolean ansiColorOutputDisabled;

    @Nullable
    private Path colorPalettePath;

    private boolean isSingleColorPalette;

    private Details details = DEFAULT_DETAILS;

    private Theme theme = DEFAULT_THEME;

    @Nullable
    private Path stdoutPath;

    @Nullable
    private Path stderrPath;

    public boolean isAnsiColorOutputDisabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAnsiColorOutputDisabled(boolean ansiColorOutputDisabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Path getColorPalettePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColorPalettePath(@Nullable Path colorPalettePath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSingleColorPalette() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSingleColorPalette(boolean singleColorPalette) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Details getDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDetails(Details details) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Theme getTheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTheme(Theme theme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.13")
    @Nullable
    public Path getStdoutPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.13")
    public void setStdoutPath(@Nullable Path stdoutPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.13")
    @Nullable
    public Path getStderrPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.13")
    public void setStderrPath(@Nullable Path stderrPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
