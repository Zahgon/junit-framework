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

import java.io.PrintWriter;
import java.util.concurrent.Callable;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.console.options.AnsiColorOptionMixin;
import picocli.CommandLine;
import picocli.CommandLine.Mixin;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;

abstract class BaseCommand<T> implements Callable<T> {

    @Spec
    CommandSpec commandSpec;

    @Mixin
    AnsiColorOptionMixin ansiColorOption;

    @Option(names = "--disable-banner", description = "Disable print out of the welcome message.")
    private boolean disableBanner;

    @SuppressWarnings("unused")
    @Option(names = { "-h", "--help" }, usageHelp = true, description = "Display help information.")
    private boolean helpRequested;

    @SuppressWarnings("unused")
    @Option(names = "--version", versionHelp = true, description = "Display version information.")
    private boolean versionRequested;

    void execute(String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void parseArgs(String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CommandLine toCommandLine() {
        return BaseCommand.initialize(new CommandLine(this));
    }

    static CommandLine initialize(CommandLine commandLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final T call() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PrintWriter getOut() {
        return commandSpec.commandLine().getOut();
    }

    private void displayBanner(PrintWriter out) {
        out.println();
        CommandLine.Help.ColorScheme colorScheme = getColorScheme();
        if (colorScheme.ansi().enabled()) {
            out.print("💚 ");
        }
        out.println(colorScheme.string("@|italic Thanks for using JUnit!|@ Support its development at @|underline https://junit.org/sponsoring|@"));
        out.println();
        out.flush();
    }

    protected final CommandLine.Help.ColorScheme getColorScheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract T execute(PrintWriter out);
}
