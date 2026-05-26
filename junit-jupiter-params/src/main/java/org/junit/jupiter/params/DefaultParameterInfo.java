/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.params;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;
import org.junit.jupiter.params.support.ParameterDeclarations;

/**
 * @since 5.13
 */
@SuppressWarnings("removal")
record DefaultParameterInfo(ParameterDeclarations declarations, ArgumentsAccessor arguments) implements org.junit.jupiter.params.support.ParameterInfo {

    @Override
    public ParameterDeclarations getDeclarations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ArgumentsAccessor getArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void store(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
