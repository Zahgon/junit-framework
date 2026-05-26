/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.api.util;

import java.util.Locale;

/**
 * Utility class to create {@code Locale}.
 *
 * @since 6.1
 */
final class JupiterLocaleUtils {

    private JupiterLocaleUtils() {
        // private constructor to prevent instantiation of utility class
    }

    public static Locale createLocale(String language, String country, String variant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Locale createLocale(String language, String country) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Locale createLocale(String language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
