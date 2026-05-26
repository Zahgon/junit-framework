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

import static org.junit.platform.commons.support.AnnotationSupport.findAnnotation;
import static org.junit.platform.commons.support.AnnotationSupport.isAnnotated;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestTemplateInvocationContextProvider;
import org.junit.platform.commons.util.Preconditions;

/**
 * {@code TestTemplateInvocationContextProvider} that supports the
 * {@link RepeatedTest @RepeatedTest} annotation.
 *
 * @since 5.0
 */
class RepeatedTestExtension implements TestTemplateInvocationContextProvider {

    @Override
    public boolean supportsTestTemplate(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<RepeatedTestInvocationContext> provideTestTemplateInvocationContexts(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int totalRepetitions(RepeatedTest repeatedTest, Method method) {
        int repetitions = repeatedTest.value();
        Preconditions.condition(repetitions > 0, () -> "Configuration error: @RepeatedTest on method [%s] must be declared with a positive 'value'.".formatted(method));
        return repetitions;
    }

    private int failureThreshold(RepeatedTest repeatedTest, Method method) {
        int failureThreshold = repeatedTest.failureThreshold();
        if (failureThreshold != Integer.MAX_VALUE) {
            int repetitions = repeatedTest.value();
            Preconditions.condition((failureThreshold > 0) && (failureThreshold < repetitions), () -> """
                Configuration error: @RepeatedTest on method [%s] must declare a \
                'failureThreshold' greater than zero and less than the total number of repetitions [%d].""".formatted(method, repetitions));
        }
        return failureThreshold;
    }

    private RepeatedTestDisplayNameFormatter displayNameFormatter(RepeatedTest repeatedTest, Method method, String displayName) {
        String pattern = Preconditions.notBlank(repeatedTest.name().strip(), () -> "Configuration error: @RepeatedTest on method [%s] must be declared with a non-empty name.".formatted(method));
        return new RepeatedTestDisplayNameFormatter(pattern, displayName);
    }
}
