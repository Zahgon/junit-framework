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

import static java.lang.System.lineSeparator;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toMap;
import static org.junit.platform.commons.support.AnnotationSupport.findAnnotation;
import static org.junit.platform.commons.support.AnnotationSupport.isAnnotated;
import static org.junit.platform.commons.support.ReflectionSupport.makeAccessible;
import static org.junit.platform.commons.util.KotlinReflectionUtils.getKotlinSuspendingFunctionParameters;
import static org.junit.platform.commons.util.KotlinReflectionUtils.isKotlinSuspendingFunction;
import static org.junit.platform.commons.util.ReflectionUtils.isInnerClass;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.extension.AnnotatedElementContext;
import org.junit.jupiter.api.extension.ExtensionConfigurationException;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.params.aggregator.AggregateWith;
import org.junit.jupiter.params.aggregator.ArgumentsAccessor;
import org.junit.jupiter.params.aggregator.ArgumentsAggregationException;
import org.junit.jupiter.params.aggregator.ArgumentsAggregator;
import org.junit.jupiter.params.aggregator.SimpleArgumentsAggregator;
import org.junit.jupiter.params.converter.ArgumentConverter;
import org.junit.jupiter.params.converter.ConvertWith;
import org.junit.jupiter.params.converter.DefaultArgumentConverter;
import org.junit.jupiter.params.support.AnnotationConsumerInitializer;
import org.junit.jupiter.params.support.FieldContext;
import org.junit.jupiter.params.support.ParameterDeclaration;
import org.junit.jupiter.params.support.ParameterDeclarations;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.function.Try;
import org.junit.platform.commons.support.ModifierSupport;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.StringUtils;

class ResolverFacade {

    static ResolverFacade create(Class<?> clazz, List<Field> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ResolverFacade create(Constructor<?> constructor, ParameterizedClass annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ResolverFacade create(Method method, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@link ResolverFacade} for the supplied {@link Executable}.
     *
     * <p>This method takes a best-effort approach at enforcing the following
     * policy for parameterized class constructors and parameterized test
     * methods that accept aggregators as arguments.
     * <ol>
     * <li>zero or more <em>indexed arguments</em> come first.</li>
     * <li>zero or more <em>aggregators</em> come next.</li>
     * <li>zero or more arguments supplied by other {@code ParameterResolver}
     * implementations come last.</li>
     * </ol>
     */
    private static ResolverFacade create(Executable executable, Annotation annotation, int indexOffset) {
        return create(executable, annotation, indexOffset, executable.getParameters());
    }

    private static ResolverFacade create(Executable executable, Annotation annotation, int indexOffset, java.lang.reflect.Parameter[] parameters) {
        NavigableMap<Integer, ExecutableParameterDeclaration> indexedParameters = new TreeMap<>();
        NavigableMap<Integer, ExecutableParameterDeclaration> aggregatorParameters = new TreeMap<>();
        for (int index = indexOffset; index < parameters.length; index++) {
            ExecutableParameterDeclaration declaration = new ExecutableParameterDeclaration(parameters[index], index, indexOffset);
            if (declaration.isAggregator()) {
                Preconditions.condition(aggregatorParameters.isEmpty() || aggregatorParameters.lastKey() == declaration.getParameterIndex() - 1, () -> """
                    @%s %s declares formal parameters in an invalid order: \
                    argument aggregators must be declared after any indexed arguments \
                    and before any arguments resolved by another ParameterResolver.""".formatted(annotation.annotationType().getSimpleName(), DefaultParameterDeclarations.describe(executable)));
                aggregatorParameters.put(declaration.getParameterIndex(), declaration);
            } else if (aggregatorParameters.isEmpty()) {
                indexedParameters.put(declaration.getParameterIndex(), declaration);
            }
        }
        return new ResolverFacade(executable, indexedParameters, new LinkedHashSet<>(aggregatorParameters.values()), indexOffset, null);
    }

    private final int parameterIndexOffset;

    private final Map<ParameterDeclaration, Resolver> resolvers;

    private final DefaultParameterDeclarations indexedParameterDeclarations;

    private final Set<? extends ResolvableParameterDeclaration> aggregatorParameters;

    @Nullable
    private final RequiredParameterCount requiredParameterCount;

    private ResolverFacade(AnnotatedElement sourceElement, NavigableMap<Integer, ? extends ResolvableParameterDeclaration> indexedParameters, Set<? extends ResolvableParameterDeclaration> aggregatorParameters, int parameterIndexOffset, @Nullable RequiredParameterCount requiredParameterCount) {
        this.aggregatorParameters = aggregatorParameters;
        this.parameterIndexOffset = parameterIndexOffset;
        this.resolvers = new ConcurrentHashMap<>(indexedParameters.size() + aggregatorParameters.size());
        this.indexedParameterDeclarations = new DefaultParameterDeclarations(sourceElement, indexedParameters);
        this.requiredParameterCount = requiredParameterCount;
    }

    ParameterDeclarations getIndexedParameterDeclarations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    RequiredParameterCount getRequiredParameterCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isSupportedParameter(ParameterContext parameterContext, EvaluatedArgumentSet arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the name of the parameter with the supplied index, if it is present
     * and declared before the aggregators.
     *
     * @return an {@code Optional} containing the name of the parameter
     */
    Optional<String> getParameterName(int parameterIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine the length of the arguments array that is considered consumed
     * by the parameter declarations in this resolver.
     *
     * <p>If an aggregator is present, all arguments are considered consumed.
     * Otherwise, the consumed argument length is the minimum of the total
     * length and the number of indexed parameter declarations.
     */
    int determineConsumedArgumentLength(int totalLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine the number of arguments that are considered consumed by the
     * parameter declarations in this resolver.
     *
     * <p>If an aggregator is present, all arguments are considered consumed.
     * Otherwise, the consumed argument count, is the number of indexes that
     * correspond to indexed parameter declarations.
     */
    int determineConsumedArgumentCount(EvaluatedArgumentSet arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ArgumentSetLifecycleMethod.ParameterResolver createLifecycleMethodParameterResolver(Method method, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve the parameter for the supplied context using the supplied
     * arguments.
     */
    @Nullable
    Object resolve(ParameterContext parameterContext, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, ResolutionCache resolutionCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<? extends ResolvableParameterDeclaration> findDeclaration(int parameterIndex) {
        ResolvableParameterDeclaration declaration = //
        this.indexedParameterDeclarations.declarationsByIndex.get(parameterIndex);
        if (declaration == null) {
            return //
            this.aggregatorParameters.stream().filter(//
            it -> it.getParameterIndex() == parameterIndex).findFirst();
        }
        return Optional.of(declaration);
    }

    void resolveAndInjectFields(Object testInstance, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, ResolutionCache resolutionCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<ParameterDeclaration> getAllParameterDeclarations() {
        return Stream.concat(this.indexedParameterDeclarations.declarationsByIndex.values().stream(), aggregatorParameters.stream());
    }

    private void setField(Object testInstance, FieldParameterDeclaration declaration, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, ResolutionCache resolutionCache) {
        Object argument = resolutionCache.resolve(declaration, () -> resolve(declaration, extensionContext, arguments, invocationIndex, Optional.empty()));
        try {
            declaration.getField().set(testInstance, argument);
        } catch (Exception e) {
            throw new JUnitException("Failed to inject parameter value into field: " + declaration.getField(), e);
        }
    }

    @Nullable
    private Object resolve(ResolvableParameterDeclaration parameterDeclaration, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, Optional<ParameterContext> parameterContext) {
        Resolver resolver = getResolver(extensionContext, parameterDeclaration);
        return parameterDeclaration.resolve(resolver, extensionContext, arguments, invocationIndex, parameterContext);
    }

    private Resolver getResolver(ExtensionContext extensionContext, ResolvableParameterDeclaration declaration) {
        return this.resolvers.computeIfAbsent(declaration, __ -> //
        this.aggregatorParameters.contains(declaration) ? //
        createAggregator(declaration, extensionContext) : createConverter(declaration, extensionContext));
    }

    private int toLogicalIndex(ParameterContext parameterContext) {
        int index = parameterContext.getIndex() - this.parameterIndexOffset;
        Preconditions.condition(index >= 0, () -> "Parameter index must be greater than or equal to zero");
        return index;
    }

    private static NavigableMap<Integer, FieldParameterDeclaration> validateFieldDeclarations(NavigableMap<Integer, List<FieldParameterDeclaration>> indexedParameters, Set<FieldParameterDeclaration> aggregatorParameters) {
        List<String> errors = new ArrayList<>();
        validateIndexedParameters(indexedParameters, errors);
        validateAggregatorParameters(aggregatorParameters, errors);
        return configurationErrorOrSuccess(errors, () -> //
        indexedParameters.entrySet().stream().collect(toMap(Map.Entry::getKey, entry -> entry.getValue().get(0), (d, __) -> d, TreeMap::new)));
    }

    private static List<String> validateLifecycleMethodParameters(ResolverFacade originalResolverFacade, ResolverFacade lifecycleMethodResolverFacade, Map<ParameterDeclaration, ResolvableParameterDeclaration> parameterDeclarationMapping) {
        List<ParameterDeclaration> actualDeclarations = lifecycleMethodResolverFacade.indexedParameterDeclarations.getAll();
        List<String> errors = new ArrayList<>();
        for (int parameterIndex = 0; parameterIndex < actualDeclarations.size(); parameterIndex++) {
            ParameterDeclaration actualDeclaration = actualDeclarations.get(parameterIndex);
            ResolvableParameterDeclaration originalDeclaration = //
            originalResolverFacade.indexedParameterDeclarations.declarationsByIndex.get(parameterIndex);
            if (originalDeclaration == null) {
                break;
            }
            if (!actualDeclaration.getParameterType().equals(originalDeclaration.getParameterType())) {
                errors.add("parameter%s with index %d is incompatible with the parameter declared on the parameterized class: expected type '%s' but found '%s'".formatted(parameterName(actualDeclaration), parameterIndex, originalDeclaration.getParameterType(), actualDeclaration.getParameterType()));
            } else if (findAnnotation(actualDeclaration.getAnnotatedElement(), ConvertWith.class).isPresent()) {
                errors.add("parameter%s with index %d must not be annotated with @ConvertWith".formatted(parameterName(actualDeclaration), parameterIndex));
            } else if (errors.isEmpty()) {
                parameterDeclarationMapping.put(actualDeclaration, originalDeclaration);
            }
        }
        return errors;
    }

    private static String parameterName(ParameterDeclaration actualDeclaration) {
        return actualDeclaration.getParameterName().map(name -> " '" + name + "'").orElse("");
    }

    private static <T> T configurationErrorOrSuccess(List<String> errors, Supplier<T> successfulResult) {
        if (errors.isEmpty()) {
            return successfulResult.get();
        } else if (errors.size() == 1) {
            throw new PreconditionViolationException("Configuration error: " + errors.get(0) + ".");
        } else {
            throw new PreconditionViolationException("%d configuration errors:%n%s".formatted(errors.size(), errors.stream().collect(joining(lineSeparator() + "- ", "- ", ""))));
        }
    }

    private static void validateIndexedParameters(NavigableMap<Integer, List<FieldParameterDeclaration>> indexedParameters, List<String> errors) {
        if (indexedParameters.isEmpty()) {
            return;
        }
        indexedParameters.forEach((index, declarations) -> validateIndexedParameterDeclarations(index, declarations, errors));
        for (int index = 0; index <= indexedParameters.lastKey(); index++) {
            if (!indexedParameters.containsKey(index)) {
                errors.add("no field annotated with @Parameter(%d) declared".formatted(index));
            }
        }
    }

    private static void validateIndexedParameterDeclarations(int index, List<FieldParameterDeclaration> declarations, List<String> errors) {
        List<Field> fields = declarations.stream().map(FieldParameterDeclaration::getField).toList();
        if (index < 0) {
            //
            declarations.stream().map(declaration -> "index must be greater than or equal to zero in @Parameter(%d) annotation on field [%s]".formatted(index, //
            declaration.getField())).forEach(errors::add);
        } else if (declarations.size() > 1) {
            errors.add("duplicate index declared in @Parameter(%d) annotation on fields %s".formatted(index, fields));
        }
        //
        fields.stream().filter(//
        ModifierSupport::isFinal).map(//
        "@Parameter field [%s] must not be declared as final"::formatted).forEach(errors::add);
    }

    private static void validateAggregatorParameters(Set<FieldParameterDeclaration> aggregatorParameters, List<String> errors) {
        //
        aggregatorParameters.stream().filter(//
        declaration -> declaration.getParameterIndex() != Parameter.UNSET_INDEX).map(declaration -> "no index may be declared in @Parameter(%d) annotation on aggregator field [%s]".formatted(declaration.getParameterIndex(), //
        declaration.getField())).forEach(errors::add);
    }

    private static Converter createConverter(ParameterDeclaration declaration, ExtensionContext extensionContext) {
        try {
            // @formatter:off
            return findAnnotation(declaration.getAnnotatedElement(), ConvertWith.class).map(ConvertWith::value).map(clazz -> ParameterizedTestSpiInstantiator.instantiate(ArgumentConverter.class, clazz, extensionContext)).map(converter -> AnnotationConsumerInitializer.initialize(declaration.getAnnotatedElement(), converter)).map(Converter::new).orElse(Converter.DEFAULT);
        }// @formatter:on
         catch (Exception ex) {
            throw parameterResolutionException("Error creating ArgumentConverter", ex, declaration.getParameterIndex());
        }
    }

    private static Aggregator createAggregator(ParameterDeclaration declaration, ExtensionContext extensionContext) {
        try {
            // @formatter:off
            return findAnnotation(declaration.getAnnotatedElement(), AggregateWith.class).map(AggregateWith::value).map(clazz -> ParameterizedTestSpiInstantiator.instantiate(ArgumentsAggregator.class, clazz, extensionContext)).map(Aggregator::new).orElse(Aggregator.DEFAULT);
        }// @formatter:on
         catch (Exception ex) {
            throw parameterResolutionException("Error creating ArgumentsAggregator", ex, declaration.getParameterIndex());
        }
    }

    private static ParameterResolutionException parameterResolutionException(String message, Exception cause, int index) {
        String fullMessage = message + " at index " + index;
        if (StringUtils.isNotBlank(cause.getMessage())) {
            fullMessage += ": " + cause.getMessage();
        }
        return new ParameterResolutionException(fullMessage, cause);
    }

    private interface Resolver {

        @Nullable
        Object resolve(ParameterContext parameterContext, int parameterIndex, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex);

        @Nullable
        Object resolve(FieldContext fieldContext, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex);
    }

    private record Converter(ArgumentConverter argumentConverter) implements Resolver {

        static final Converter DEFAULT = new Converter(DefaultArgumentConverter.INSTANCE);

        @Override
        @Nullable
        public Object resolve(ParameterContext parameterContext, int parameterIndex, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public Object resolve(FieldContext fieldContext, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private record Aggregator(ArgumentsAggregator argumentsAggregator) implements Resolver {

        private static final Aggregator DEFAULT = new Aggregator(new SimpleArgumentsAggregator() {

            @Override
            protected Object aggregateArguments(ArgumentsAccessor accessor, Class<?> targetType, AnnotatedElementContext context, int parameterIndex) throws ArgumentsAggregationException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });

        @Override
        @Nullable
        public Object resolve(ParameterContext parameterContext, int parameterIndex, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public Object resolve(FieldContext fieldContext, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private record DefaultParameterDeclarations(AnnotatedElement sourceElement, NavigableMap<Integer, ? extends ResolvableParameterDeclaration> declarationsByIndex) implements ParameterDeclarations {

        @Override
        public AnnotatedElement getSourceElement() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<ParameterDeclaration> getFirst() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<ParameterDeclaration> getAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<ParameterDeclaration> get(int parameterIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getSourceElementDescription() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static String describe(AnnotatedElement sourceElement) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private abstract static class ResolvableParameterDeclaration implements ParameterDeclaration {

        /**
         * Determine if the supplied {@link Parameter} is an aggregator (i.e., of
         * type {@link ArgumentsAccessor} or annotated with {@link AggregateWith}).
         *
         * @return {@code true} if the parameter is an aggregator
         */
        boolean isAggregator() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Nullable
        abstract Object resolve(Resolver resolver, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, Optional<ParameterContext> originalParameterContext);
    }

    private static class FieldParameterDeclaration extends ResolvableParameterDeclaration implements FieldContext {

        private final Field field;

        private final int index;

        FieldParameterDeclaration(Field field, int index) {
            this.field = field;
            this.index = index;
        }

        @Override
        public Field getField() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Field getAnnotatedElement() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<?> getParameterType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getParameterIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<String> getParameterName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public Object resolve(Resolver resolver, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, Optional<ParameterContext> originalParameterContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class ExecutableParameterDeclaration extends ResolvableParameterDeclaration {

        private final java.lang.reflect.Parameter parameter;

        private final int index;

        private final int indexOffset;

        ExecutableParameterDeclaration(java.lang.reflect.Parameter parameter, int index, int indexOffset) {
            this.parameter = parameter;
            this.index = index;
            this.indexOffset = indexOffset;
        }

        @Override
        public java.lang.reflect.Parameter getAnnotatedElement() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<?> getParameterType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getParameterIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<String> getParameterName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public Object resolve(Resolver resolver, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, Optional<ParameterContext> originalParameterContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private ParameterContext toParameterContext(ExtensionContext extensionContext, Optional<ParameterContext> originalParameterContext) {
            Optional<Object> target = originalParameterContext.flatMap(ParameterContext::getTarget);
            if (target.isEmpty()) {
                target = extensionContext.getTestInstance();
            }
            return toParameterContext(target);
        }

        private ParameterContext toParameterContext(Optional<Object> target) {
            return new ParameterContext() {

                @Override
                public java.lang.reflect.Parameter getParameter() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public int getIndex() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public Optional<Object> getTarget() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            };
        }
    }

    private record DefaultArgumentSetLifecycleMethodParameterResolver(ResolverFacade originalResolverFacade, ResolverFacade lifecycleMethodResolverFacade, Map<ParameterDeclaration, ResolvableParameterDeclaration> parameterDeclarationMapping) implements ArgumentSetLifecycleMethod.ParameterResolver {

        @Override
        public boolean supports(ParameterContext parameterContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public Object resolve(ParameterContext parameterContext, ExtensionContext extensionContext, EvaluatedArgumentSet arguments, int invocationIndex, ResolutionCache resolutionCache) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    record RequiredParameterCount(int value, String reason) {
    }
}
