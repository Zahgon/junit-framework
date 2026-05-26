/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.params.support;

import static org.apiguardian.api.API.Status.INTERNAL;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Named;

/**
 * Customized parameter name and its associated argument value.
 *
 * <p>Although this class implements {@link Named} for technical reasons, it
 * serves a different purpose than {@link Named#of(String, Object)} and is only
 * used for internal display name processing.
 *
 * @since 6.0
 */
@API(status = INTERNAL, since = "6.0")
public class ParameterNameAndArgument implements Named<@Nullable Object> {

    private final String name;

    @Nullable
    private final Object argument;

    public ParameterNameAndArgument(String name, @Nullable Object argument) {
        this.name = name;
        this.argument = argument;
    }

    /**
     * Get the customized name of the parameter.
     */
    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the argument for the parameter.
     */
    @Override
    @Nullable
    public Object getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
