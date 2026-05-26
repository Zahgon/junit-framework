/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.execution;

import static org.apiguardian.api.API.Status.INTERNAL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.TestInstances;
import org.junit.platform.commons.util.Preconditions;

@API(status = INTERNAL, since = "5.4")
public class DefaultTestInstances implements TestInstances {

    public static DefaultTestInstances of(Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultTestInstances of(TestInstances testInstances, Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final List<Object> instances;

    private DefaultTestInstances(List<Object> instances) {
        this.instances = Preconditions.notEmpty(instances, "instances must not be empty");
    }

    @Override
    public Object getInnermostInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Object> getEnclosingInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Object> getAllInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Optional<T> findInstance(Class<T> requiredType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
