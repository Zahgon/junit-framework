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

import static java.util.Objects.requireNonNull;
import static org.junit.platform.commons.support.AnnotationSupport.findAnnotation;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ExtensionContext.Namespace;
import org.junit.jupiter.api.extension.TestTemplateInvocationContextProvider;

/**
 * @since 5.0
 */
class ParameterizedTestExtension extends ParameterizedInvocationContextProvider<ParameterizedTestInvocationContext> implements TestTemplateInvocationContextProvider {

    static final String DECLARATION_CONTEXT_KEY = "context";

    @Override
    public boolean supportsTestTemplate(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<ParameterizedTestInvocationContext> provideTestTemplateInvocationContexts(ExtensionContext extensionContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean mayReturnZeroTestTemplateInvocationContexts(ExtensionContext extensionContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ParameterizedTestContext getDeclarationContext(ExtensionContext extensionContext) {
        return requireNonNull(//
        getStore(extensionContext).get(DECLARATION_CONTEXT_KEY, ParameterizedTestContext.class));
    }

    private ExtensionContext.Store getStore(ExtensionContext context) {
        return context.getStore(Namespace.create(ParameterizedTestExtension.class, context.getRequiredTestMethod()));
    }
}
