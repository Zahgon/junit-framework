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

import static java.util.Collections.unmodifiableMap;
import static java.util.Objects.requireNonNull;
import static org.apiguardian.api.API.Status.INTERNAL;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.DiscoveryIssue;
import org.junit.platform.engine.OutputDirectoryCreator;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestEngine;

/**
 * Represents the result of test discovery of the configured
 * {@linkplain TestEngine test engines}.
 *
 * @since 1.7
 */
@API(status = INTERNAL, since = "1.7", consumers = { "org.junit.platform.testkit", "org.junit.platform.suite.engine" })
public class LauncherDiscoveryResult {

    private final Map<TestEngine, EngineResultInfo> testEngineResults;

    private final ConfigurationParameters configurationParameters;

    private final OutputDirectoryCreator outputDirectoryCreator;

    LauncherDiscoveryResult(Map<TestEngine, EngineResultInfo> testEngineResults, ConfigurationParameters configurationParameters, OutputDirectoryCreator outputDirectoryCreator) {
        this.testEngineResults = unmodifiableMap(new LinkedHashMap<>(testEngineResults));
        this.configurationParameters = configurationParameters;
        this.outputDirectoryCreator = outputDirectoryCreator;
    }

    public TestDescriptor getEngineTestDescriptor(TestEngine testEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.13")
    public List<DiscoveryIssue> getDiscoveryIssues(TestEngine testEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    EngineResultInfo getEngineResult(TestEngine testEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ConfigurationParameters getConfigurationParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    OutputDirectoryCreator getOutputDirectoryCreator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<TestEngine> getTestEngines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean containsCriticalIssuesOrContainsTests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Collection<TestDescriptor> getEngineTestDescriptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LauncherDiscoveryResult withRetainedEngines(Predicate<? super TestDescriptor> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<TestEngine, EngineResultInfo> retainEngines(Predicate<? super TestDescriptor> predicate) {
        var retainedEngines = new LinkedHashMap<>(this.testEngineResults);
        retainedEngines.entrySet().removeIf(entry -> !predicate.test(entry.getValue().getRootDescriptor()));
        return retainedEngines;
    }

    static class EngineResultInfo {

        static EngineResultInfo completed(TestDescriptor rootDescriptor, DiscoveryIssueNotifier discoveryIssueNotifier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static EngineResultInfo errored(TestDescriptor rootDescriptor, DiscoveryIssueNotifier discoveryIssueNotifier, Throwable cause) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private final TestDescriptor rootDescriptor;

        @Nullable
        private final Throwable cause;

        private final DiscoveryIssueNotifier discoveryIssueNotifier;

        EngineResultInfo(TestDescriptor rootDescriptor, DiscoveryIssueNotifier discoveryIssueNotifier, @Nullable Throwable cause) {
            this.rootDescriptor = rootDescriptor;
            this.discoveryIssueNotifier = discoveryIssueNotifier;
            this.cause = cause;
        }

        TestDescriptor getRootDescriptor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        DiscoveryIssueNotifier getDiscoveryIssueNotifier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Optional<Throwable> getCause() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean containsCriticalIssuesOrContainsTests() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
