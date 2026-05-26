/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.commons.support.conversion;

import org.junit.platform.commons.util.Preconditions;

class StringToCharacterConverter implements StringToObjectConverter {

    @Override
    public boolean canConvertTo(Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Character convert(String source, Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
