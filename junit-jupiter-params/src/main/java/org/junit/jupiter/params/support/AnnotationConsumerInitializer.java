/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.jupiter.params.support;

import static java.util.Collections.emptyList;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.platform.commons.support.AnnotationSupport.findAnnotation;
import static org.junit.platform.commons.support.AnnotationSupport.findRepeatableAnnotations;
import static org.junit.platform.commons.support.HierarchyTraversalMode.BOTTOM_UP;
import static org.junit.platform.commons.support.ReflectionSupport.findMethods;
import java.lang.annotation.Annotation;
import java.lang.annotation.Repeatable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import org.apiguardian.api.API;
import org.junit.platform.commons.JUnitException;

/**
 * {@code AnnotationConsumerInitializer} is an internal helper class for
 * initializing {@link AnnotationConsumer AnnotationConsumers}.
 *
 * @since 5.0
 */
@API(status = INTERNAL, since = "5.0")
public final class AnnotationConsumerInitializer {

    private static final List<MethodSignature> methodSignatures = //
    List.//
    of(//
    new MethodSignature("accept", 1, 0), //
    new MethodSignature("provideArguments", 3, 2), //
    new MethodSignature("provideArguments", 2, 1), new MethodSignature("convert", 3, 2));

    private static final Predicate<Method> consumesAnnotation = //
    methodSignatures.stream().map(//
    signature -> (Predicate<Method>) signature::matches).reduce(method -> false, Predicate::or);

    private AnnotationConsumerInitializer() {
        /* no-op */
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public static <T> T initialize(AnnotatedElement annotatedElement, T annotationConsumerInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T extends Annotation> List<T> findAnnotations(AnnotatedElement annotatedElement, Class<T> annotationType) {
        return annotationType.isAnnotationPresent(Repeatable.class) ? findRepeatableAnnotations(annotatedElement, annotationType) : findAnnotation(annotatedElement, annotationType).map(Collections::singletonList).orElse(emptyList());
    }

    private static <T> Class<? extends Annotation> findConsumedAnnotationType(T annotationConsumerInstance) {
        Method method = findMethods(annotationConsumerInstance.getClass(), consumesAnnotation, BOTTOM_UP).get(0);
        return getAnnotationType(method);
    }

    @SuppressWarnings("unchecked")
    private static Class<? extends Annotation> getAnnotationType(Method method) {
        int annotationIndex = //
        methodSignatures.stream().filter(//
        signature -> signature.matches(method)).//
        findFirst().map(//
        MethodSignature::annotationParameterIndex).orElse(0);
        return (Class<? extends Annotation>) method.getParameterTypes()[annotationIndex];
    }

    private static <A extends Annotation> void initializeAnnotationConsumer(AnnotationConsumer<A> instance, A annotation) {
        try {
            instance.accept(annotation);
        } catch (Exception ex) {
            throw new JUnitException("Failed to initialize AnnotationConsumer: " + instance, ex);
        }
    }

    /**
     * Annotation-consuming method signature.
     */
    private record MethodSignature(String methodName, int parameterCount, int annotationParameterIndex) {

        boolean matches(Method method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
