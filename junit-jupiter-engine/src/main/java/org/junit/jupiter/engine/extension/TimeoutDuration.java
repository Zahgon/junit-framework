/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.engine.extension;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Timeout;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.util.Preconditions;

/**
 * @since 5.5
 */
record TimeoutDuration(long value, TimeUnit unit) {

    static TimeoutDuration from(Timeout timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TimeoutDuration(long value, TimeUnit unit) {
        Preconditions.condition(value > 0, () -> "timeout duration must be a positive number: " + value);
        this.value = value;
        this.unit = Preconditions.notNull(unit, "timeout unit must not be null");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration toDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ChronoUnit toChronoUnit() {
        return switch(unit) {
            case NANOSECONDS ->
                ChronoUnit.NANOS;
            case MICROSECONDS ->
                ChronoUnit.MICROS;
            case MILLISECONDS ->
                ChronoUnit.MILLIS;
            case SECONDS ->
                ChronoUnit.SECONDS;
            case MINUTES ->
                ChronoUnit.MINUTES;
            case HOURS ->
                ChronoUnit.HOURS;
            case DAYS ->
                ChronoUnit.DAYS;
            default ->
                throw new JUnitException("Could not map TimeUnit " + unit + " to ChronoUnit");
        };
    }
}
