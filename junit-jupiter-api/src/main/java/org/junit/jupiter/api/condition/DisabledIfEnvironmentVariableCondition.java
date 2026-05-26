/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.api.condition;

import static org.junit.jupiter.api.extension.ConditionEvaluationResult.disabled;
import static org.junit.jupiter.api.extension.ConditionEvaluationResult.enabled;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.platform.commons.util.Preconditions;

/**
 * {@link ExecutionCondition} for {@link DisabledIfEnvironmentVariable @DisabledIfEnvironmentVariable}.
 *
 * @since 5.1
 * @see DisabledIfEnvironmentVariable
 */
class DisabledIfEnvironmentVariableCondition extends AbstractRepeatableAnnotationCondition<DisabledIfEnvironmentVariable> {

    private static final ConditionEvaluationResult ENABLED = ConditionEvaluationResult.enabled("No @DisabledIfEnvironmentVariable conditions resulting in 'disabled' execution encountered");

    DisabledIfEnvironmentVariableCondition() {
        super(DisabledIfEnvironmentVariable.class);
    }

    @Override
    protected ConditionEvaluationResult getNoDisabledConditionsEncounteredResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ConditionEvaluationResult evaluate(DisabledIfEnvironmentVariable annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the value of the named environment variable.
     *
     * <p>The default implementation delegates to
     * {@link System#getenv(String)}. Can be overridden in a subclass for
     * testing purposes.
     */
    @Nullable
    protected String getEnvironmentVariable(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
