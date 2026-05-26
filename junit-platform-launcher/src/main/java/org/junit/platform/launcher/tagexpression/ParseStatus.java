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

import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;

/**
 * @since 1.1
 */
class ParseStatus {

    static ParseStatus success() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParseStatus problemParsing(Token token, String representation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParseStatus missingOpeningParenthesis(Token token, String representation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParseStatus missingClosingParenthesis(Token token, String representation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParseStatus missingRhsOperand(Token token, String representation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParseStatus errorAt(Token token, String operatorRepresentation, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParseStatus missingOperatorBetween(TokenWith<TagExpression> lhs, TokenWith<TagExpression> rhs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ParseStatus emptyTagExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String format(int indexInTagExpression) {
        return "<" + indexInTagExpression + ">";
    }

    private static ParseStatus error(@Nullable String errorMessage) {
        return new ParseStatus(errorMessage);
    }

    @Nullable
    final String errorMessage;

    private ParseStatus(@Nullable String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public ParseStatus process(Supplier<ParseStatus> step) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isSuccess() {
        return errorMessage == null;
    }
}
