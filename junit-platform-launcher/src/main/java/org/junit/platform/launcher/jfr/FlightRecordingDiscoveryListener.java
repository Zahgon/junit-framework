/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.launcher.jfr;

import static org.apiguardian.api.API.Status.INTERNAL;
import java.util.HashMap;
import java.util.Map;
import jdk.jfr.Category;
import jdk.jfr.Event;
import jdk.jfr.Label;
import jdk.jfr.Name;
import jdk.jfr.StackTrace;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.engine.DiscoveryFilter;
import org.junit.platform.engine.DiscoveryIssue;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.launcher.EngineDiscoveryResult;
import org.junit.platform.launcher.LauncherDiscoveryListener;
import org.junit.platform.launcher.LauncherDiscoveryRequest;

/**
 * A {@link LauncherDiscoveryListener} that generates Java Flight Recorder
 * events.
 *
 * @since 1.8
 * @see <a href="https://openjdk.java.net/jeps/328">JEP 328: Flight Recorder</a>
 */
@API(status = INTERNAL, since = "6.0")
class FlightRecordingDiscoveryListener implements LauncherDiscoveryListener {

    private final Map<org.junit.platform.engine.UniqueId, EngineDiscoveryEvent> engineDiscoveryEvents = new HashMap<>();

    @Nullable
    private LauncherDiscoveryEvent launcherDiscoveryEvent;

    @Override
    public void launcherDiscoveryStarted(LauncherDiscoveryRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void launcherDiscoveryFinished(LauncherDiscoveryRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineDiscoveryStarted(org.junit.platform.engine.UniqueId engineId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void engineDiscoveryFinished(org.junit.platform.engine.UniqueId engineId, EngineDiscoveryResult result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void issueEncountered(org.junit.platform.engine.UniqueId engineId, DiscoveryIssue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Category({ "JUnit", "Discovery" })
    @StackTrace(false)
    abstract static class DiscoveryEvent extends Event {
    }

    @Label("Test Discovery")
    @Name("org.junit.LauncherDiscovery")
    static class LauncherDiscoveryEvent extends DiscoveryEvent {

        @Label("Number of selectors")
        int selectors;

        @Label("Number of filters")
        int filters;
    }

    @Label("Engine Discovery")
    @Name("org.junit.EngineDiscovery")
    static class EngineDiscoveryEvent extends DiscoveryEvent {

        @UniqueId
        @Label("Unique Id")
        @Nullable
        String uniqueId;

        @Label("Result")
        @Nullable
        String result;
    }

    @Label("Discovery Issue")
    @Name("org.junit.DiscoveryIssue")
    static class DiscoveryIssueEvent extends DiscoveryEvent {

        @Label("Engine Id")
        @Nullable
        String engineId;

        @Label("Severity")
        @Nullable
        String severity;

        @Label("Message")
        @Nullable
        String message;

        @Label("Source")
        @Nullable
        String source;

        @Label("Cause")
        @Nullable
        String cause;
    }
}
