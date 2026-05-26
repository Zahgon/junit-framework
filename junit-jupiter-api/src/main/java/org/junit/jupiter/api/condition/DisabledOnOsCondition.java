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

import java.util.Arrays;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.platform.commons.util.Preconditions;

/**
 * {@link ExecutionCondition} for {@link DisabledOnOs @DisabledOnOs}.
 *
 * @since 5.1
 * @see DisabledOnOs
 */
class DisabledOnOsCondition extends AbstractOsBasedExecutionCondition<DisabledOnOs> {

    DisabledOnOsCondition() {
        super(DisabledOnOs.class);
    }

    @Override
    ConditionEvaluationResult evaluateExecutionCondition(DisabledOnOs annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isEnabledBasedOnOs(DisabledOnOs annotation) {
        OS[] operatingSystems = annotation.value();
        if (operatingSystems.length == 0) {
            return false;
        }
        return Arrays.stream(operatingSystems).noneMatch(OS::isCurrentOs);
    }

    private boolean isEnabledBasedOnArchitecture(DisabledOnOs annotation) {
        String[] architectures = annotation.architectures();
        if (architectures.length == 0) {
            return false;
        }
        return Arrays.stream(architectures).noneMatch(CURRENT_ARCHITECTURE::equalsIgnoreCase);
    }
}
