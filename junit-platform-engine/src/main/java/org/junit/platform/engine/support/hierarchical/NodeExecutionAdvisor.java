/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine.support.hierarchical;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.support.hierarchical.Node.ExecutionMode;

/**
 * @since 1.3.1
 */
class NodeExecutionAdvisor {

    private final Map<TestDescriptor, ExecutionMode> forcedDescendantExecutionModeByTestDescriptor = new HashMap<>();

    private final Map<TestDescriptor, ResourceLock> resourceLocksByTestDescriptor = new HashMap<>();

    void forceDescendantExecutionMode(TestDescriptor testDescriptor, ExecutionMode executionMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void useResourceLock(TestDescriptor testDescriptor, ResourceLock resourceLock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void removeResourceLock(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<ExecutionMode> getForcedExecutionMode(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<ExecutionMode> lookupExecutionModeForcedByAncestor(TestDescriptor testDescriptor) {
        ExecutionMode value = forcedDescendantExecutionModeByTestDescriptor.get(testDescriptor);
        if (value != null) {
            return Optional.of(value);
        }
        return testDescriptor.getParent().flatMap(this::lookupExecutionModeForcedByAncestor);
    }

    ResourceLock getResourceLock(TestDescriptor testDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
