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

import java.util.Collection;
import org.junit.platform.engine.TestTag;

/**
 * @since 1.1
 */
class TagExpressions {

    static TagExpression tag(String tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TagExpression none() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TagExpression any() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TagExpression not(TagExpression toNegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TagExpression and(TagExpression lhs, TagExpression rhs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static TagExpression or(TagExpression lhs, TagExpression rhs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TagExpressions() {
    }
}
