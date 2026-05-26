/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.vintage.engine.descriptor;

import static org.apiguardian.api.API.Status.INTERNAL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.descriptor.ClassSource;
import org.junit.platform.engine.support.hierarchical.OpenTest4JAwareThrowableCollector;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;
import org.junit.runner.Description;
import org.junit.runner.Request;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runners.ParentRunner;
import org.junit.runners.model.RunnerScheduler;

/**
 * @since 4.12
 */
@API(status = INTERNAL, since = "4.12")
public class RunnerTestDescriptor extends VintageTestDescriptor {

    private static final Logger logger = LoggerFactory.getLogger(RunnerTestDescriptor.class);

    private final Set<Description> rejectedExclusions = new HashSet<>();

    private Runner runner;

    private final boolean ignored;

    private boolean wasFiltered;

    @Nullable
    private List<Filter> filters = new ArrayList<>();

    public RunnerTestDescriptor(UniqueId uniqueId, Class<?> testClass, Runner runner, boolean ignored) {
        super(uniqueId, runner.getDescription(), testClass.getSimpleName(), ClassSource.from(testClass));
        this.runner = runner;
        this.ignored = ignored;
    }

    @Override
    public String getLegacyReportingName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Request toRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Runner getRunner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean tryToExcludeFromRunner(Description description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean tryToFilterRunner(Description description) {
        if (runner instanceof Filterable filterable) {
            ExcludeDescriptionFilter filter = new ExcludeDescriptionFilter(description);
            try {
                filterable.filter(filter);
            } catch (NoTestsRemainException ignore) {
                // it's safe to ignore this exception because childless TestDescriptors will get pruned
            }
            return filter.wasSuccessful();
        }
        return false;
    }

    @Override
    protected boolean canBeRemovedFromHierarchy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void prune() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void logIncompleteFiltering() {
        if (runner instanceof Filterable) {
            logger.warn(() -> //
            "Runner " + getRunnerToReport().getClass().getName() + " (used on class " + getLegacyReportingName() + ") was not able to satisfy all filter requests.");
        } else {
            warnAboutUnfilterableRunner();
        }
    }

    private void warnAboutUnfilterableRunner() {
        logger.warn(() -> //
        "Runner " + getRunnerToReport().getClass().getName() + " (used on class " + getLegacyReportingName() + //
        ") does not support filtering" + " and will therefore be run completely.");
    }

    public Optional<List<Filter>> getFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void applyFilters(Consumer<RunnerTestDescriptor> childrenCreator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Runner getRunnerToReport() {
        return (runner instanceof RunnerDecorator decorator) ? decorator.getDecoratedRunner() : runner;
    }

    public boolean isIgnored() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutorService(ExecutorService executorService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ExcludeDescriptionFilter extends Filter {

        private final Description description;

        private boolean successful;

        ExcludeDescriptionFilter(Description description) {
            this.description = description;
        }

        @Override
        public boolean shouldRun(Description description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String describe() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean wasSuccessful() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
