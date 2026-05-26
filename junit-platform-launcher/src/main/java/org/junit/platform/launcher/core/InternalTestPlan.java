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

import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.TestPlan;

/**
 * @since 1.4
 */
class InternalTestPlan extends TestPlan {

    private final AtomicBoolean executionStarted = new AtomicBoolean(false);

    private final LauncherDiscoveryResult discoveryResult;

    private final TestPlan delegate;

    static InternalTestPlan from(LauncherDiscoveryResult discoveryResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private InternalTestPlan(LauncherDiscoveryResult discoveryResult, TestPlan delegate) {
        super(delegate.containsTests(), delegate.getConfigurationParameters(), delegate.getOutputDirectoryCreator());
        this.discoveryResult = discoveryResult;
        this.delegate = delegate;
    }

    void markStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    LauncherDiscoveryResult getDiscoveryResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestPlan getDelegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addInternal(TestIdentifier testIdentifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeInternal(UniqueId uniqueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TestIdentifier> getRoots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TestIdentifier> getParent(TestIdentifier child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TestIdentifier> getChildren(TestIdentifier parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TestIdentifier> getChildren(UniqueId parentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TestIdentifier getTestIdentifier(UniqueId uniqueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long countTestIdentifiers(Predicate<? super TestIdentifier> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TestIdentifier> getDescendants(TestIdentifier parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsTests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
