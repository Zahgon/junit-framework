/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.launcher.tagexpression;

/**
 * @since 1.1
 */
record Token(int startIndex, String rawString) {

    String string() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int strippedTokenStartIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLeftOf(Token token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int lastCharacterIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int endIndexExclusive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Token concatenate(Token rightOfThis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
