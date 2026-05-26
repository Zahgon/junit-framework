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

import static org.junit.platform.commons.support.AnnotationSupport.findRepeatableAnnotations;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TemplateInvocationValidationException;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.support.AnnotationConsumerInitializer;
import org.junit.jupiter.params.support.ParameterDeclarations;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.commons.util.Preconditions;

class ParameterizedInvocationContextProvider<T> {

    protected Stream<T> provideInvocationContexts(ExtensionContext extensionContext, ParameterizedDeclarationContext<T> declarationContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> void validateInvokedAtLeastOnce(long invocationCount, ParameterizedDeclarationContext<T> declarationContext) {
        if (invocationCount == 0 && !declarationContext.isAllowingZeroInvocations()) {
            String message = "Configuration error: You must configure at least one set of arguments for this @%s".formatted(declarationContext.getAnnotationName());
            throw new TemplateInvocationValidationException(message);
        }
    }

    private static List<ArgumentsSource> collectArgumentSources(ParameterizedDeclarationContext<?> declarationContext) {
        List<ArgumentsSource> argumentsSources = findRepeatableAnnotations(declarationContext.getAnnotatedElement(), ArgumentsSource.class);
        Preconditions.notEmpty(argumentsSources, () -> "Configuration error: You must configure at least one arguments source for this @%s".formatted(declarationContext.getAnnotationName()));
        return argumentsSources;
    }

    protected static Stream<? extends Arguments> arguments(ArgumentsProvider provider, ParameterDeclarations parameters, ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
