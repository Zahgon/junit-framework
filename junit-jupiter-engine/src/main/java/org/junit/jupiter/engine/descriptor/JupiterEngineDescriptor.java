/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.descriptor;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.jupiter.engine.descriptor.JupiterTestDescriptor.toExecutionMode;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.jupiter.engine.extension.MutableExtensionRegistry;
import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.descriptor.EngineDescriptor;
import org.junit.platform.engine.support.hierarchical.Node;

/**
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public class JupiterEngineDescriptor extends EngineDescriptor implements Node<JupiterEngineExecutionContext> {

    public static final String ENGINE_ID = "junit-jupiter";

    private final JupiterConfiguration configuration;

    public JupiterEngineDescriptor(UniqueId uniqueId, JupiterConfiguration configuration) {
        super(uniqueId, "JUnit Jupiter");
        this.configuration = configuration;
    }

    public JupiterConfiguration getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionMode getExecutionMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JupiterEngineExecutionContext prepare(JupiterEngineExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cleanUp(JupiterEngineExecutionContext context) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
