/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.commons.util;

import static java.util.Collections.synchronizedMap;
import static java.util.stream.Collectors.toCollection;
import static java.util.stream.Collectors.toSet;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.platform.commons.util.ReflectionUtils.HierarchyTraversalMode.BOTTOM_UP;
import static org.junit.platform.commons.util.ReflectionUtils.HierarchyTraversalMode.TOP_DOWN;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.function.Try;
import org.junit.platform.commons.io.Resource;
import org.junit.platform.commons.io.ResourceFilter;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.support.scanning.ClassFilter;
import org.junit.platform.commons.support.scanning.ClasspathScanner;

/**
 * Collection of utilities for working with the Java reflection APIs.
 *
 * <h2>DISCLAIMER</h2>
 *
 * <p>These utilities are intended solely for usage within the JUnit framework
 * itself. <strong>Any usage by external parties is not supported.</strong>
 * Use at your own risk!
 *
 * <p>Some utilities are published via the maintained {@code ReflectionSupport}
 * class.
 *
 * @since 1.0
 * @see org.junit.platform.commons.support.ReflectionSupport
 */
@API(status = INTERNAL, since = "1.0")
public final class ReflectionUtils {

    private static final Logger logger = LoggerFactory.getLogger(ReflectionUtils.class);

    private ReflectionUtils() {
        /* no-op */
    }

    /**
     * Modes in which a hierarchy can be traversed &mdash; for example, when
     * searching for methods or fields within a class hierarchy.
     */
    public enum HierarchyTraversalMode {

        /**
         * Traverse the hierarchy using top-down semantics.
         */
        TOP_DOWN,
        /**
         * Traverse the hierarchy using bottom-up semantics.
         */
        BOTTOM_UP
    }

    // Pattern: "java.lang.String[]", "int[]", "int[][][][]", etc.
    // ?> => non-capturing atomic group
    // ++ => possessive quantifier
    private static final Pattern SOURCE_CODE_SYNTAX_ARRAY_PATTERN = Pattern.compile("^([^\\[\\]]+)((?>\\[\\])++)$");

    static final Class<?>[] EMPTY_CLASS_ARRAY = new Class<?>[0];

    private static final ClasspathScanner classpathScanner = ClasspathScannerLoader.getInstance();

    /**
     * Cache for equivalent methods on an interface implemented by the declaring class.
     * @since 1.11
     * @see #getInterfaceMethodIfPossible(Method, Class)
     */
    private static final Map<Method, Method> interfaceMethodCache = synchronizedMap(new LruCache<>(255));

    /**
     * Set of fully qualified class names for which no cycles have been detected
     * in inner class hierarchies.
     * <p>This serves as a cache to avoid repeated cycle detection for classes
     * that have already been checked.
     * @since 1.6
     * @see #detectInnerClassCycle(Class, CycleErrorHandling)
     */
    private static final Set<String> noCyclesDetectedCache = ConcurrentHashMap.newKeySet();

    /**
     * Internal cache of common class names mapped to their types.
     */
    private static final Map<String, Class<?>> classNameToTypeMap;

    /**
     * Internal cache of primitive types mapped to their wrapper types.
     */
    private static final Map<Class<?>, Class<?>> primitiveToWrapperMap;

    static {
        // @formatter:off
        List<Class<?>> commonTypes = Arrays.asList(boolean.class, byte.class, char.class, short.class, int.class, long.class, float.class, double.class, void.class, boolean[].class, byte[].class, char[].class, short[].class, int[].class, long[].class, float[].class, double[].class, boolean[][].class, byte[][].class, char[][].class, short[][].class, int[][].class, long[][].class, float[][].class, double[][].class, Boolean.class, Byte.class, Character.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Void.class, String.class, Boolean[].class, Byte[].class, Character[].class, Short[].class, Integer[].class, Long[].class, Float[].class, Double[].class, String[].class, Boolean[][].class, Byte[][].class, Character[][].class, Short[][].class, Integer[][].class, Long[][].class, Float[][].class, Double[][].class, String[][].class);
        // @formatter:on
        Map<String, Class<?>> classNamesToTypes = new HashMap<>(64);
        commonTypes.forEach(type -> {
            classNamesToTypes.put(type.getName(), type);
            classNamesToTypes.put(type.getCanonicalName(), type);
        });
        classNameToTypeMap = Collections.unmodifiableMap(classNamesToTypes);
        primitiveToWrapperMap = createPrimitivesToWrapperMap();
    }

    @SuppressWarnings("IdentityHashMapUsage")
    private static Map<Class<?>, Class<?>> createPrimitivesToWrapperMap() {
        Map<Class<?>, Class<?>> primitivesToWrappers = new IdentityHashMap<>(8);
        primitivesToWrappers.put(boolean.class, Boolean.class);
        primitivesToWrappers.put(byte.class, Byte.class);
        primitivesToWrappers.put(char.class, Character.class);
        primitivesToWrappers.put(short.class, Short.class);
        primitivesToWrappers.put(int.class, Integer.class);
        primitivesToWrappers.put(long.class, Long.class);
        primitivesToWrappers.put(float.class, Float.class);
        primitivesToWrappers.put(double.class, Double.class);
        return Collections.unmodifiableMap(primitivesToWrappers);
    }

    public static boolean isPublic(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isPublic(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isPrivate(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isPrivate(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.4")
    public static boolean isNotPrivate(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.1")
    public static boolean isNotPrivate(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAbstract(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.13")
    public static boolean isNotAbstract(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAbstract(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.13")
    public static boolean isNotAbstract(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isStatic(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.4")
    public static boolean isNotStatic(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isStatic(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @API(status = INTERNAL, since = "1.1")
    public static boolean isNotStatic(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.5
     */
    @API(status = INTERNAL, since = "1.5")
    public static boolean isFinal(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.5
     */
    @API(status = INTERNAL, since = "1.5")
    public static boolean isNotFinal(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.5
     */
    @API(status = INTERNAL, since = "1.5")
    public static boolean isFinal(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.5
     */
    @API(status = INTERNAL, since = "1.5")
    public static boolean isNotFinal(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if the supplied class is an <em>inner class</em> (i.e., a
     * non-static member class).
     *
     * <p>Technically speaking (i.e., according to the Java Language
     * Specification), "an inner class may be a non-static member class, a
     * local class, or an anonymous class." However, this method does not
     * return {@code true} for a local or anonymous class.
     *
     * @param clazz the class to check; never {@code null}
     * @return {@code true} if the class is an <em>inner class</em>
     */
    public static boolean isInnerClass(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@return whether the supplied {@code object} is an instance of a record class}
     * @since 1.12
     */
    @API(status = INTERNAL, since = "1.12")
    public static boolean isRecordObject(@Nullable Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@return whether the supplied {@code clazz} is a record class}
     * @since 1.12
     */
    @API(status = INTERNAL, since = "1.12")
    public static boolean isRecordClass(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if the return type of the supplied method is primitive {@code void}.
     *
     * @param method the method to test; never {@code null}
     * @return {@code true} if the method's return type is {@code void}
     */
    public static boolean returnsPrimitiveVoid(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if the supplied object is an array.
     *
     * @param obj the object to test; potentially {@code null}
     * @return {@code true} if the object is an array
     */
    public static boolean isArray(@Nullable Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if the supplied object is a multidimensional array.
     *
     * @param obj the object to test; potentially {@code null}
     * @return {@code true} if the object is a multidimensional array
     * @since 1.3.2
     */
    @API(status = INTERNAL, since = "1.3.2")
    public static boolean isMultidimensionalArray(@Nullable Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if an object of the supplied source type can be assigned to the
     * supplied target type for the purpose of reflective method invocations.
     *
     * <p>In contrast to {@link Class#isAssignableFrom(Class)}, this method
     * returns {@code true} if the target type represents a primitive type whose
     * wrapper matches the supplied source type. In addition, this method also supports
     * <a href="https://docs.oracle.com/javase/specs/jls/se8/html/jls-5.html#jls-5.1.2">
     * widening conversions</a> for primitive target types.
     *
     * @param sourceType the non-primitive target type; never {@code null}
     * @param targetType the target type; never {@code null}
     * @return {@code true} if an object of the source type is assignment compatible
     * with the target type
     * @since 1.8
     * @see Class#isInstance(Object)
     * @see Class#isAssignableFrom(Class)
     * @see #isAssignableTo(Object, Class)
     */
    public static boolean isAssignableTo(Class<?> sourceType, Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if the supplied object can be assigned to the supplied target
     * type for the purpose of reflective method invocations.
     *
     * <p>In contrast to {@link Class#isInstance(Object)}, this method returns
     * {@code true} if the target type represents a primitive type whose wrapper
     * matches the supplied object's type. In addition, this method also supports
     * <a href="https://docs.oracle.com/javase/specs/jls/se8/html/jls-5.html#jls-5.1.2">
     * widening conversions</a> for primitive types and their corresponding
     * wrapper types.
     *
     * <p>If the supplied object is {@code null} and the supplied type does not
     * represent a primitive type, this method returns {@code true}.
     *
     * @param obj the object to test for assignment compatibility; potentially {@code null}
     * @param targetType the type to check against; never {@code null}
     * @return {@code true} if the object is assignment compatible
     * @see Class#isInstance(Object)
     * @see Class#isAssignableFrom(Class)
     * @see #isAssignableTo(Class, Class)
     */
    public static boolean isAssignableTo(@Nullable Object obj, Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if Java supports a <em>widening primitive conversion</em> from the
     * supplied source type to the supplied <strong>primitive</strong> target type.
     */
    static boolean isWideningConversion(Class<?> sourceType, Class<?> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the wrapper type for the supplied primitive type.
     *
     * @param type the primitive type for which to retrieve the wrapper type
     * @return the corresponding wrapper type or {@code null} if the
     * supplied type is not a primitive type
     */
    @Nullable
    public static Class<?> getWrapperType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#newInstance(Class, Object...)
     * @see #newInstance(Constructor, Object...)
     */
    public static <T> T newInstance(Class<T> clazz, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new instance of type {@code T} by invoking the supplied constructor
     * with the supplied arguments.
     *
     * <p>The constructor will be made accessible if necessary, and any checked
     * exception will be {@linkplain ExceptionUtils#throwAsUncheckedException masked}
     * as an unchecked exception.
     *
     * @param constructor the constructor to invoke; never {@code null}
     * @param args the arguments to pass to the constructor
     * @return the new instance; never {@code null}
     * @see #newInstance(Class, Object...)
     * @see ExceptionUtils#throwAsUncheckedException(Throwable)
     */
    public static <T> T newInstance(Constructor<T> constructor, @Nullable Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Try to read the value of a potentially inaccessible or nonexistent field.
     *
     * <p>If the field does not exist or an exception occurs while reading it, a
     * failed {@link Try} is returned that contains the corresponding exception.
     *
     * @param clazz the class where the field is declared; never {@code null}
     * @param fieldName the name of the field; never {@code null} or empty
     * @param instance the instance from where the value is to be read; may
     * be {@code null} for a static field
     * @since 1.4
     * @see #tryToReadFieldValue(Field)
     * @see #tryToReadFieldValue(Field, Object)
     */
    @API(status = INTERNAL, since = "1.4")
    public static <T> Try<Object> tryToReadFieldValue(Class<T> clazz, String fieldName, @Nullable T instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Try to read the value of a potentially inaccessible static field.
     *
     * <p>If an exception occurs while reading the field, a failed {@link Try}
     * is returned that contains the corresponding exception.
     *
     * @param field the field to read; never {@code null}
     * @since 1.4
     * @see #tryToReadFieldValue(Field, Object)
     * @see #tryToReadFieldValue(Class, String, Object)
     */
    @API(status = INTERNAL, since = "1.4")
    public static Try<@Nullable Object> tryToReadFieldValue(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.4
     * @see org.junit.platform.commons.support.ReflectionSupport#tryToReadFieldValue(Field, Object)
     * @see #tryToReadFieldValue(Class, String, Object)
     */
    @API(status = INTERNAL, since = "1.4")
    public static Try<@Nullable Object> tryToReadFieldValue(Field field, @Nullable Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read the values of the supplied fields, making each field accessible if
     * necessary and {@linkplain ExceptionUtils#throwAsUncheckedException masking}
     * any checked exception as an unchecked exception.
     *
     * @param fields the list of fields to read; never {@code null}
     * @param instance the instance from which the values are to be read; may
     * be {@code null} for static fields
     * @return an immutable list of the values of the specified fields; never
     * {@code null} but may be empty or contain {@code null} entries
     */
    public static List<?> readFieldValues(List<Field> fields, @Nullable Object instance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Read the values of the supplied fields, making each field accessible if
     * necessary, {@linkplain ExceptionUtils#throwAsUncheckedException masking}
     * any checked exception as an unchecked exception, and filtering out fields
     * that do not pass the supplied {@code predicate}.
     *
     * @param fields the list of fields to read; never {@code null}
     * @param instance the instance from which the values are to be read; may
     * be {@code null} for static fields
     * @param predicate the field filter; never {@code null}
     * @return an immutable list of the values of the specified fields; never
     * {@code null} but may be empty or contain {@code null} entries
     */
    public static List<?> readFieldValues(List<Field> fields, @Nullable Object instance, Predicate<Field> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#invokeMethod(Method, Object, Object...)
     */
    @Nullable
    public static Object invokeMethod(Method method, @Nullable Object target, @Nullable Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.4
     * @see org.junit.platform.commons.support.ReflectionSupport#tryToLoadClass(String)
     */
    @API(status = INTERNAL, since = "1.4")
    public static Try<Class<?>> tryToLoadClass(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load a class by its <em>primitive name</em> or <em>fully qualified name</em>,
     * using the supplied {@link ClassLoader}.
     *
     * <p>See {@link org.junit.platform.commons.support.ReflectionSupport#tryToLoadClass(String)}
     * for details on support for class names for arrays.
     *
     * @param name the name of the class to load; never {@code null} or blank
     * @param classLoader the {@code ClassLoader} to use; never {@code null}
     * @throws JUnitException if the class could not be loaded
     * @since 1.11
     * @see #tryToLoadClass(String, ClassLoader)
     */
    @API(status = INTERNAL, since = "1.11")
    public static Class<?> loadRequiredClass(String name, ClassLoader classLoader) throws JUnitException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Try to load a class by its <em>primitive name</em> or <em>fully qualified
     * name</em>, using the supplied {@link ClassLoader}.
     *
     * <p>See {@link org.junit.platform.commons.support.ReflectionSupport#tryToLoadClass(String)}
     * for details on support for class names for arrays.
     *
     * @param name the name of the class to load; never {@code null} or blank
     * @param classLoader the {@code ClassLoader} to use; never {@code null}
     * @since 1.4
     * @see #tryToLoadClass(String)
     */
    @API(status = INTERNAL, since = "1.4")
    public static Try<Class<?>> tryToLoadClass(String name, ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ResourceSupport#tryToGetResources(String)
     */
    @API(status = INTERNAL, since = "1.12")
    public static Try<Set<Resource>> tryToGetResources(String classpathResourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ResourceSupport#tryToGetResources(String, ClassLoader)
     */
    @API(status = INTERNAL, since = "1.12")
    public static Try<Set<Resource>> tryToGetResources(String classpathResourceName, ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Class<?> loadArrayType(ClassLoader classLoader, String componentTypeName, int dimensions) throws ClassNotFoundException {
        Class<?> componentType = classNameToTypeMap.containsKey(componentTypeName) ? classNameToTypeMap.get(componentTypeName) : Class.forName(componentTypeName, false, classLoader);
        return Array.newInstance(componentType, new int[dimensions]).getClass();
    }

    /**
     * Build the <em>fully qualified method name</em> for the method described by the
     * supplied class and method.
     *
     * <p>Note that the class is not necessarily the class in which the method is
     * declared.
     *
     * @param clazz the class from which the method should be referenced; never {@code null}
     * @param method the method; never {@code null}
     * @return fully qualified method name; never {@code null}
     * @since 1.4
     * @see #getFullyQualifiedMethodName(Class, String, Class...)
     */
    public static String getFullyQualifiedMethodName(Class<?> clazz, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the <em>fully qualified method name</em> for the method described by the
     * supplied class, method name, and parameter types.
     *
     * <p>Note that the class is not necessarily the class in which the method is
     * declared.
     *
     * @param clazz the class from which the method should be referenced; never {@code null}
     * @param methodName the name of the method; never {@code null} or blank
     * @param parameterTypes the parameter types of the method; may be {@code null} or empty
     * @return fully qualified method name; never {@code null}
     */
    public static String getFullyQualifiedMethodName(Class<?> clazz, String methodName, Class<?>@Nullable ... parameterTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the <em>fully qualified method name</em> for the method described by the
     * supplied class name, method name, and parameter types.
     *
     * <p>Note that the class is not necessarily the class in which the method is
     * declared.
     *
     * @param className the name of the class from which the method should be referenced;
     * never {@code null}
     * @param methodName the name of the method; never {@code null} or blank
     * @param parameterTypeNames the parameter type names of the method; may be
     * empty but not {@code null}
     * @return fully qualified method name; never {@code null}
     * @since 1.11
     */
    @API(status = INTERNAL, since = "1.11")
    public static String getFullyQualifiedMethodName(String className, String methodName, String parameterTypeNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the supplied <em>fully qualified method name</em> into a 3-element
     * {@code String[]} with the following content.
     *
     * <ul>
     *   <li>index {@code 0}: the fully qualified class name</li>
     *   <li>index {@code 1}: the name of the method</li>
     *   <li>index {@code 2}: a comma-separated list of parameter types, or a
     *       blank string if the method does not declare any formal parameters</li>
     * </ul>
     *
     * @param fullyQualifiedMethodName a <em>fully qualified method name</em>,
     * never {@code null} or blank
     * @return a 3-element array of strings containing the parsed values
     */
    public static String[] parseFullyQualifiedMethodName(String fullyQualifiedMethodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the supplied <em>fully qualified field name</em> into a 2-element
     * {@code String[]} with the following content.
     *
     * <ul>
     *   <li>index {@code 0}: the fully qualified class name</li>
     *   <li>index {@code 1}: the name of the field</li>
     * </ul>
     *
     * @param fullyQualifiedFieldName a <em>fully qualified field name</em>,
     * never {@code null} or blank
     * @return a 2-element array of strings containing the parsed values
     * @since 1.11
     */
    @API(status = INTERNAL, since = "1.11")
    public static String[] parseFullyQualifiedFieldName(String fullyQualifiedFieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<Path> getAllClasspathRootDirectories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#findAllClassesInClasspathRoot(URI, Predicate, Predicate)
     */
    public static List<Class<?>> findAllClassesInClasspathRoot(URI root, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     * @see org.junit.platform.commons.support.ReflectionSupport#streamAllClassesInClasspathRoot(URI, Predicate, Predicate)
     */
    public static Stream<Class<?>> streamAllClassesInClasspathRoot(URI root, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.1
     */
    public static List<Class<?>> findAllClassesInClasspathRoot(URI root, ClassFilter classFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.11
     */
    public static List<Resource> findAllResourcesInClasspathRoot(URI root, ResourceFilter resourceFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     */
    public static Stream<Class<?>> streamAllClassesInClasspathRoot(URI root, ClassFilter classFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.11
     */
    public static Stream<Resource> streamAllResourcesInClasspathRoot(URI root, ResourceFilter resourceFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#findAllClassesInPackage(String, Predicate, Predicate)
     */
    public static List<Class<?>> findAllClassesInPackage(String basePackageName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * since 1.10
     * @see org.junit.platform.commons.support.ReflectionSupport#streamAllClassesInPackage(String, Predicate, Predicate)
     */
    public static Stream<Class<?>> streamAllClassesInPackage(String basePackageName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.1
     */
    public static List<Class<?>> findAllClassesInPackage(String basePackageName, ClassFilter classFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.11
     */
    public static List<Resource> findAllResourcesInPackage(String basePackageName, ResourceFilter resourceFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     */
    public static Stream<Class<?>> streamAllClassesInPackage(String basePackageName, ClassFilter classFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.11
     */
    public static Stream<Resource> streamAllResourcesInPackage(String basePackageName, ResourceFilter resourceFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.1.1
     * @see org.junit.platform.commons.support.ReflectionSupport#findAllClassesInModule(String, Predicate, Predicate)
     */
    public static List<Class<?>> findAllClassesInModule(String moduleName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 6.1
     * @see org.junit.platform.commons.support.ReflectionSupport#findAllClassesInModule(Module, Predicate, Predicate)
     */
    public static List<Class<?>> findAllClassesInModule(Module module, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     * @see org.junit.platform.commons.support.ReflectionSupport#streamAllClassesInModule(String, Predicate, Predicate)
     */
    public static Stream<Class<?>> streamAllClassesInModule(String moduleName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.1.1
     */
    public static List<Class<?>> findAllClassesInModule(String moduleName, ClassFilter classFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 6.1
     */
    public static List<Class<?>> findAllClassesInModule(Module module, ClassFilter classFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.11
     */
    public static List<Resource> findAllResourcesInModule(String moduleName, ResourceFilter resourceFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 6.1
     */
    public static List<Resource> findAllResourcesInModule(Module module, ResourceFilter resourceFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     */
    public static Stream<Class<?>> streamAllClassesInModule(String moduleName, ClassFilter classFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.11
     */
    public static Stream<Resource> streamAllResourcesInModule(String moduleName, ResourceFilter resourceFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#findNestedClasses(Class, Predicate)
     */
    public static List<Class<?>> findNestedClasses(Class<?> clazz, Predicate<Class<?>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.13.2
     */
    @API(status = INTERNAL, since = "1.13.2")
    public static List<Class<?>> findNestedClasses(Class<?> clazz, Predicate<Class<?>> predicate, CycleErrorHandling errorHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if a nested class within the supplied class, or inherited by the
     * supplied class, that conforms to the supplied predicate is present.
     *
     * <p>This method does <strong>not</strong> search for nested classes
     * recursively.
     *
     * <p>This method detects cycles in <em>inner</em> class hierarchies &mdash;
     * from the supplied class up to the outermost enclosing class &mdash; and
     * throws a {@link JUnitException} if such a cycle is detected. Cycles within
     * inner class hierarchies <em>below</em> the supplied class are not detected
     * by this method.
     *
     * @param clazz the class to be searched; never {@code null}
     * @param predicate the predicate against which the list of nested classes is
     * checked; never {@code null}
     * @return {@code true} if such a nested class is present
     * @throws JUnitException if a cycle is detected within an inner class hierarchy
     * @since 1.13.2
     */
    @API(status = INTERNAL, since = "1.13.2")
    public static boolean isNestedClassPresent(Class<?> clazz, Predicate<Class<?>> predicate, CycleErrorHandling errorHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     * @see org.junit.platform.commons.support.ReflectionSupport#streamNestedClasses(Class, Predicate)
     */
    @API(status = INTERNAL, since = "1.10")
    public static Stream<Class<?>> streamNestedClasses(Class<?> clazz, Predicate<Class<?>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.13.2
     */
    @API(status = INTERNAL, since = "1.13.2")
    public static Stream<Class<?>> streamNestedClasses(Class<?> clazz, Predicate<Class<?>> predicate, CycleErrorHandling errorHandling) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Visit <em>all</em> nested classes without support for short-circuiting
     * in order to ensure all of them are checked for class cycles.
     */
    private static void visitAllNestedClasses(Class<?> clazz, Predicate<Class<?>> predicate, Consumer<Class<?>> consumer, CycleErrorHandling errorHandling) {
        if (!isSearchable(clazz)) {
            return;
        }
        if (isInnerClass(clazz) && predicate.test(clazz)) {
            if (detectInnerClassCycle(clazz, errorHandling)) {
                return;
            }
        }
        try {
            // Candidates in current class
            for (Class<?> nestedClass : toSortedMutableList(clazz.getDeclaredClasses())) {
                if (predicate.test(nestedClass)) {
                    consumer.accept(nestedClass);
                    if (detectInnerClassCycle(nestedClass, errorHandling)) {
                        return;
                    }
                }
            }
        } catch (NoClassDefFoundError error) {
            logger.debug(error, () -> "Failed to retrieve declared classes for " + clazz.getName());
        }
        // Search class hierarchy
        visitAllNestedClasses(clazz.getSuperclass(), predicate, consumer, errorHandling);
        // Search interface hierarchy
        for (Class<?> ifc : clazz.getInterfaces()) {
            visitAllNestedClasses(ifc, predicate, consumer, errorHandling);
        }
    }

    /**
     * Detect a cycle in the inner class hierarchy in which the supplied class
     * resides &mdash; from the supplied class up to the outermost enclosing class
     * &mdash; and throw a {@link JUnitException} if a cycle is detected.
     * <p>This method does <strong>not</strong> detect cycles within inner class
     * hierarchies <em>below</em> the supplied class.
     * <p>If the supplied class is not an inner class and does not have a
     * searchable superclass, this method is effectively a no-op.
     *
     * @since 1.6
     * @see #isInnerClass(Class)
     * @see #isSearchable(Class)
     */
    private static boolean detectInnerClassCycle(Class<?> clazz, CycleErrorHandling errorHandling) {
        Preconditions.notNull(clazz, "Class must not be null");
        String className = clazz.getName();
        if (noCyclesDetectedCache.contains(className)) {
            return false;
        }
        Class<?> superclass = clazz.getSuperclass();
        if (isInnerClass(clazz) && isSearchable(superclass)) {
            for (Class<?> enclosing = clazz.getEnclosingClass(); enclosing != null; enclosing = enclosing.getEnclosingClass()) {
                if (superclass.equals(enclosing)) {
                    errorHandling.handle(clazz, enclosing);
                    return true;
                }
            }
        }
        noCyclesDetectedCache.add(className);
        return false;
    }

    /**
     * Get the sole declared, non-synthetic {@link Constructor} for the supplied class.
     *
     * <p>Throws a {@link org.junit.platform.commons.PreconditionViolationException}
     * if the supplied class declares more than one non-synthetic constructor.
     *
     * @param clazz the class to get the constructor for
     * @return the sole declared constructor; never {@code null}
     * @see Class#getDeclaredConstructors()
     * @see Class#isSynthetic()
     */
    @SuppressWarnings("unchecked")
    public static <T> Constructor<T> getDeclaredConstructor(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find all constructors in the supplied class that match the supplied predicate.
     *
     * <p>Note that this method may return {@linkplain Class#isSynthetic() synthetic}
     * constructors. If you wish to ignore synthetic constructors, you may filter
     * them out with the supplied {@code predicate} or filter them out of the list
     * returned by this method.
     *
     * @param clazz the class in which to search for constructors; never {@code null}
     * @param predicate the predicate to use to test for a match; never {@code null}
     * @return an immutable list of all such constructors found; never {@code null}
     * but potentially empty
     * @see Class#getDeclaredConstructors()
     * @see Class#isSynthetic()
     */
    public static List<Constructor<?>> findConstructors(Class<?> clazz, Predicate<Constructor<?>> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#findFields(Class, Predicate, org.junit.platform.commons.support.HierarchyTraversalMode)
     */
    public static List<Field> findFields(Class<?> clazz, Predicate<Field> predicate, HierarchyTraversalMode traversalMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     * @see org.junit.platform.commons.support.ReflectionSupport#streamFields(Class, Predicate, org.junit.platform.commons.support.HierarchyTraversalMode)
     */
    @API(status = INTERNAL, since = "1.10")
    public static Stream<Field> streamFields(Class<?> clazz, Predicate<Field> predicate, HierarchyTraversalMode traversalMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<Field> findAllFieldsInHierarchy(Class<?> clazz, HierarchyTraversalMode traversalMode) {
        Preconditions.notNull(clazz, "Class must not be null");
        Preconditions.notNull(traversalMode, "HierarchyTraversalMode must not be null");
        // @formatter:off
        Field[] localFields = getDeclaredFields(clazz).stream().filter(field -> !field.isSynthetic()).toArray(Field[]::new);
        // @formatter:on
        List<Field> superclassFields = getSuperclassFields(clazz, traversalMode);
        List<Field> interfaceFields = getInterfaceFields(clazz, traversalMode);
        List<Field> fields = new ArrayList<>(superclassFields.size() + interfaceFields.size() + localFields.length);
        if (traversalMode == TOP_DOWN) {
            fields.addAll(superclassFields);
            fields.addAll(interfaceFields);
        }
        Collections.addAll(fields, localFields);
        if (traversalMode == BOTTOM_UP) {
            fields.addAll(interfaceFields);
            fields.addAll(superclassFields);
        }
        return fields;
    }

    /**
     * Determine if a {@link Method} matching the supplied {@link Predicate}
     * is present within the type hierarchy of the specified class, beginning
     * with the specified class or interface and traversing up the type
     * hierarchy until such a method is found or the type hierarchy is exhausted.
     *
     * @param clazz the class or interface in which to find the method; never
     * {@code null}
     * @param predicate the predicate to use to test for a match; never
     * {@code null}
     * @return {@code true} if such a method is present
     * @see #findMethod(Class, String, String)
     * @see #findMethod(Class, String, Class...)
     */
    public static boolean isMethodPresent(Class<?> clazz, Predicate<Method> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Try to get the {@link Method} in the specified class with the specified
     * name and parameter types.
     *
     * <p>This method delegates to {@link Class#getMethod(String, Class...)} but
     * catches any exception thrown.
     *
     * @param clazz the class in which to search for the method; never {@code null}
     * @param methodName the name of the method to get; never {@code null} or blank
     * @param parameterTypes the parameter types of the method; may be {@code null}
     * or empty
     * @return a successful {@link Try} containing the method or a failed
     * {@link Try} containing the {@link NoSuchMethodException} thrown by
     * {@code Class#getMethod()}; never {@code null}
     * @since 1.4
     */
    @API(status = INTERNAL, since = "1.4")
    public static Try<Method> tryToGetMethod(Class<?> clazz, String methodName, Class<?>@Nullable ... parameterTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine a corresponding interface method for the given method handle, if possible.
     * <p>This is particularly useful for arriving at a public exported type on the Java
     * Module System which can be reflectively invoked without an illegal access warning.
     * @param method the method to be invoked, potentially from an implementation class;
     * never {@code null}
     * @param targetClass the target class to check for declared interfaces;
     * potentially {@code null}
     * @return the corresponding interface method, or the original method if none found
     * @since 1.11
     */
    @API(status = INTERNAL, since = "1.11")
    @SuppressWarnings("ReferenceEquality")
    public static Method getInterfaceMethodIfPossible(Method method, @Nullable Class<?> targetClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Method findInterfaceMethodIfPossible(Method method, Class<?>[] parameterTypes, Class<?> startClass, Class<?> endClass) {
        Class<?> current = startClass;
        while (current != null && current != endClass) {
            for (Class<?> ifc : current.getInterfaces()) {
                try {
                    return ifc.getMethod(method.getName(), parameterTypes);
                } catch (NoSuchMethodException ex) {
                    // ignore
                }
            }
            current = current.getSuperclass();
        }
        return method;
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#findMethod(Class, String, String)
     */
    public static Optional<Method> findMethod(Class<?> clazz, String methodName, @Nullable String parameterTypeNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     */
    @API(status = INTERNAL, since = "1.10")
    public static Class<?>[] resolveParameterTypes(Class<?> clazz, String methodName, @Nullable String parameterTypeNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Class<?> loadRequiredParameterType(Class<?> clazz, String methodName, String typeName) {
        ClassLoader classLoader = ClassLoaderUtils.getClassLoader(clazz);
        // @formatter:off
        return tryToLoadClass(typeName, classLoader).getNonNullOrThrow(cause -> new JUnitException("Failed to load parameter type [%s] for method [%s] in class [%s].".formatted(typeName, methodName, clazz.getName()), cause));
        // @formatter:on
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#findMethod(Class, String, Class...)
     */
    public static Optional<Method> findMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Optional<Method> findMethod(Class<?> clazz, Predicate<Method> predicate) {
        Preconditions.notNull(clazz, "Class must not be null");
        Preconditions.notNull(predicate, "Predicate must not be null");
        for (Class<?> current = clazz; isSearchable(current); current = current.getSuperclass()) {
            // Search for match in current type
            List<Method> methods = current.isInterface() ? getMethods(current) : getDeclaredMethods(current, BOTTOM_UP);
            for (Method method : methods) {
                if (predicate.test(method)) {
                    return Optional.of(method);
                }
            }
            // Search for match in interfaces implemented by current type
            for (Class<?> ifc : current.getInterfaces()) {
                Optional<Method> optional = findMethod(ifc, predicate);
                if (optional.isPresent()) {
                    return optional;
                }
            }
        }
        return Optional.empty();
    }

    /**
     * Find the first {@link Method} of the supplied class or interface that
     * meets the specified criteria, beginning with the specified class or
     * interface and traversing up the type hierarchy until such a method is
     * found or the type hierarchy is exhausted.
     *
     * <p>Use this method as an alternative to
     * {@link #findMethod(Class, String, Class...)} for use cases in which the
     * method is required to be present.
     *
     * @param clazz the class or interface in which to find the method;
     * never {@code null}
     * @param methodName the name of the method to find; never {@code null}
     * or empty
     * @param parameterTypes the types of parameters accepted by the method,
     * if any; never {@code null}
     * @return the {@code Method} found; never {@code null}
     * @throws JUnitException if no method is found
     *
     * @since 1.7
     * @see #findMethod(Class, String, Class...)
     */
    @API(status = INTERNAL, since = "1.7")
    public static Method getRequiredMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find all {@linkplain Method methods} of the supplied class or interface
     * that match the specified {@code predicate}, using top-down search semantics
     * within the type hierarchy.
     *
     * <p>The results will not contain instance methods that are <em>overridden</em>.
     *
     * @param clazz the class or interface in which to find the methods; never {@code null}
     * @param predicate the method filter; never {@code null}
     * @return an immutable list of all such methods found; never {@code null}
     * @see HierarchyTraversalMode#TOP_DOWN
     * @see #findMethods(Class, Predicate, HierarchyTraversalMode)
     */
    public static List<Method> findMethods(Class<?> clazz, Predicate<Method> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see org.junit.platform.commons.support.ReflectionSupport#findMethods(Class, Predicate, org.junit.platform.commons.support.HierarchyTraversalMode)
     */
    public static List<Method> findMethods(Class<?> clazz, Predicate<Method> predicate, HierarchyTraversalMode traversalMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.10
     * @see org.junit.platform.commons.support.ReflectionSupport#streamMethods(Class, Predicate, org.junit.platform.commons.support.HierarchyTraversalMode)
     */
    @API(status = INTERNAL, since = "1.10")
    public static Stream<Method> streamMethods(Class<?> clazz, Predicate<Method> predicate, HierarchyTraversalMode traversalMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find all non-synthetic methods in the superclass and interface hierarchy,
     * excluding Object.
     */
    private static List<Method> findAllMethodsInHierarchy(Class<?> clazz, HierarchyTraversalMode traversalMode) {
        Preconditions.notNull(clazz, "Class must not be null");
        Preconditions.notNull(traversalMode, "HierarchyTraversalMode must not be null");
        // @formatter:off
        Method[] localMethods = getDeclaredMethods(clazz, traversalMode).stream().filter(method -> !method.isSynthetic()).toArray(Method[]::new);
        Method[] superclassMethods = getSuperclassMethods(clazz, traversalMode).stream().filter(method -> isNotOverriddenByLocalMethods(method, localMethods)).toArray(Method[]::new);
        Method[] interfaceMethods = getInterfaceMethods(clazz, traversalMode).stream().filter(method -> isNotOverriddenByLocalMethods(method, localMethods)).toArray(Method[]::new);
        // @formatter:on
        List<Method> methods = new ArrayList<>(superclassMethods.length + interfaceMethods.length + localMethods.length);
        if (traversalMode == TOP_DOWN) {
            Collections.addAll(methods, superclassMethods);
            Collections.addAll(methods, interfaceMethods);
        }
        Collections.addAll(methods, localMethods);
        if (traversalMode == BOTTOM_UP) {
            Collections.addAll(methods, interfaceMethods);
            Collections.addAll(methods, superclassMethods);
        }
        return methods;
    }

    /**
     * Custom alternative to {@link Class#getDeclaredFields()} that sorts the
     * fields and converts them to a mutable list.
     */
    private static List<Field> getDeclaredFields(Class<?> clazz) {
        return toSortedMutableList(clazz.getDeclaredFields());
    }

    /**
     * Custom alternative to {@link Class#getMethods()} that sorts the methods
     * and converts them to a mutable list.
     */
    private static List<Method> getMethods(Class<?> clazz) {
        return toSortedMutableList(clazz.getMethods());
    }

    /**
     * Custom alternative to {@link Class#getDeclaredMethods()} that sorts the
     * methods and converts them to a mutable list.
     *
     * <p>In addition, the list returned by this method includes interface
     * default methods which are either prepended or appended to the list of
     * declared methods depending on the supplied traversal mode.
     */
    private static List<Method> getDeclaredMethods(Class<?> clazz, HierarchyTraversalMode traversalMode) {
        // Note: getDefaultMethods() already sorts the methods,
        List<Method> defaultMethods = getDefaultMethods(clazz);
        List<Method> declaredMethods = toSortedMutableList(clazz.getDeclaredMethods());
        // Take the traversal mode into account in order to retain the inherited
        // nature of interface default methods.
        if (traversalMode == BOTTOM_UP) {
            declaredMethods.addAll(defaultMethods);
            return declaredMethods;
        } else {
            defaultMethods.addAll(declaredMethods);
            return defaultMethods;
        }
    }

    /**
     * Get a sorted, mutable list of all default methods present in interfaces
     * implemented by the supplied class which are also <em>visible</em> within
     * the supplied class.
     *
     * @see <a href="https://docs.oracle.com/javase/specs/jls/se8/html/jls-6.html#d5e9652">Method Visibility</a>
     * in the Java Language Specification
     */
    private static List<Method> getDefaultMethods(Class<?> clazz) {
        // @formatter:off
        // Visible default methods are interface default methods that have not
        // been overridden.
        List<Method> visibleDefaultMethods = Arrays.stream(clazz.getMethods()).filter(Method::isDefault).collect(toCollection(ArrayList::new));
        if (visibleDefaultMethods.isEmpty()) {
            return visibleDefaultMethods;
        }
        return Arrays.stream(clazz.getInterfaces()).map(ReflectionUtils::getMethods).flatMap(List::stream).filter(visibleDefaultMethods::contains).collect(toCollection(ArrayList::new));
        // @formatter:on
    }

    private static List<Field> toSortedMutableList(Field[] fields) {
        return toSortedMutableList(fields, ReflectionUtils::defaultFieldSorter);
    }

    private static List<Method> toSortedMutableList(Method[] methods) {
        return toSortedMutableList(methods, ReflectionUtils::defaultMethodSorter);
    }

    private static List<Class<?>> toSortedMutableList(Class<?>[] classes) {
        return toSortedMutableList(classes, ReflectionUtils::defaultClassSorter);
    }

    private static <T> List<T> toSortedMutableList(T[] items, Comparator<? super T> comparator) {
        List<T> result = new ArrayList<>(items.length);
        Collections.addAll(result, items);
        result.sort(comparator);
        return result;
    }

    /**
     * Field comparator inspired by JUnit 4's {@code org.junit.internal.MethodSorter}
     * implementation.
     */
    private static int defaultFieldSorter(Field field1, Field field2) {
        return Integer.compare(field1.getName().hashCode(), field2.getName().hashCode());
    }

    /**
     * Method comparator based upon JUnit 4's {@code org.junit.internal.MethodSorter}
     * implementation.
     */
    private static int defaultMethodSorter(Method method1, Method method2) {
        String name1 = method1.getName();
        String name2 = method2.getName();
        int comparison = Integer.compare(name1.hashCode(), name2.hashCode());
        if (comparison == 0) {
            comparison = name1.compareTo(name2);
            if (comparison == 0) {
                comparison = method1.toString().compareTo(method2.toString());
            }
        }
        return comparison;
    }

    /**
     * Class comparator to achieve deterministic but nonobvious order.
     */
    private static int defaultClassSorter(Class<?> class1, Class<?> class2) {
        String name1 = class1.getName();
        String name2 = class2.getName();
        int comparison = Integer.compare(name1.hashCode(), name2.hashCode());
        if (comparison == 0) {
            comparison = name1.compareTo(name2);
        }
        return comparison;
    }

    private static List<Method> getInterfaceMethods(Class<?> clazz, HierarchyTraversalMode traversalMode) {
        List<Method> allInterfaceMethods = new ArrayList<>();
        for (Class<?> ifc : clazz.getInterfaces()) {
            // @formatter:off
            Method[] localInterfaceMethods = getMethods(ifc).stream().filter(m -> !isAbstract(m)).toArray(Method[]::new);
            Method[] superinterfaceMethods = getInterfaceMethods(ifc, traversalMode).stream().filter(method -> isNotOverriddenByLocalMethods(method, localInterfaceMethods)).toArray(Method[]::new);
            // @formatter:on
            if (traversalMode == TOP_DOWN) {
                Collections.addAll(allInterfaceMethods, superinterfaceMethods);
            }
            Collections.addAll(allInterfaceMethods, localInterfaceMethods);
            if (traversalMode == BOTTOM_UP) {
                Collections.addAll(allInterfaceMethods, superinterfaceMethods);
            }
        }
        return allInterfaceMethods;
    }

    private static List<Field> getInterfaceFields(Class<?> clazz, HierarchyTraversalMode traversalMode) {
        List<Field> allInterfaceFields = new ArrayList<>();
        for (Class<?> ifc : clazz.getInterfaces()) {
            Field[] localInterfaceFields = ifc.getFields();
            Arrays.sort(localInterfaceFields, ReflectionUtils::defaultFieldSorter);
            List<Field> superinterfaceFields = getInterfaceFields(ifc, traversalMode);
            if (traversalMode == TOP_DOWN) {
                allInterfaceFields.addAll(superinterfaceFields);
            }
            Collections.addAll(allInterfaceFields, localInterfaceFields);
            if (traversalMode == BOTTOM_UP) {
                allInterfaceFields.addAll(superinterfaceFields);
            }
        }
        return allInterfaceFields;
    }

    private static List<Field> getSuperclassFields(Class<?> clazz, HierarchyTraversalMode traversalMode) {
        Class<?> superclass = clazz.getSuperclass();
        if (!isSearchable(superclass)) {
            return Collections.emptyList();
        }
        return findAllFieldsInHierarchy(superclass, traversalMode);
    }

    private static List<Method> getSuperclassMethods(Class<?> clazz, HierarchyTraversalMode traversalMode) {
        Class<?> superclass = clazz.getSuperclass();
        if (!isSearchable(superclass)) {
            return Collections.emptyList();
        }
        return findAllMethodsInHierarchy(superclass, traversalMode);
    }

    private static boolean isNotOverriddenByLocalMethods(Method method, Method[] localMethods) {
        for (Method local : localMethods) {
            if (isMethodOverriddenBy(method, local)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isMethodOverriddenBy(Method upper, Method lower) {
        // A static method cannot override anything.
        if (Modifier.isStatic(lower.getModifiers())) {
            return false;
        }
        // Cannot override a private, static, or final method.
        int modifiers = upper.getModifiers();
        if (Modifier.isPrivate(modifiers) || Modifier.isStatic(modifiers) || Modifier.isFinal(modifiers)) {
            return false;
        }
        // Cannot override a package-private method in another package.
        if (isPackagePrivate(upper) && !isDeclaredInSamePackage(upper, lower)) {
            return false;
        }
        return hasCompatibleSignature(upper, lower.getName(), lower.getParameterTypes());
    }

    /**
     * @since 5.14.1
     */
    @API(status = INTERNAL, since = "5.14.1")
    public static boolean isPackagePrivate(Member member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isDeclaredInSamePackage(Method m1, Method m2) {
        return isDeclaredInSamePackage(m1.getDeclaringClass(), m2.getDeclaringClass());
    }

    /**
     * @since 5.14.1
     */
    @API(status = INTERNAL, since = "5.14.1")
    public static boolean isDeclaredInSamePackage(Class<?> c1, Class<?> c2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if the supplied candidate method (typically a method higher in
     * the type hierarchy) has a signature that is compatible with a method that
     * has the supplied name and parameter types, taking method sub-signatures
     * and generics into account.
     */
    private static boolean hasCompatibleSignature(Method candidate, String methodName, Class<?>[] parameterTypes) {
        if (!methodName.equals(candidate.getName())) {
            return false;
        }
        if (parameterTypes.length != candidate.getParameterCount()) {
            return false;
        }
        Class<?>[] candidateParameterTypes = candidate.getParameterTypes();
        // trivial case: parameter types exactly match
        if (Arrays.equals(parameterTypes, candidateParameterTypes)) {
            return true;
        }
        // param count is equal, but types do not match exactly: check for method sub-signatures
        // https://docs.oracle.com/javase/specs/jls/se8/html/jls-8.html#jls-8.4.2
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> lowerType = parameterTypes[i];
            Class<?> upperType = candidateParameterTypes[i];
            if (!upperType.isAssignableFrom(lowerType)) {
                return false;
            }
        }
        // lower is sub-signature of upper: check for generics in upper method
        return isGeneric(candidate);
    }

    static boolean isGeneric(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isGeneric(Type type) {
        return type instanceof TypeVariable || type instanceof GenericArrayType;
    }

    /**
     * @since 1.11
     */
    @API(status = INTERNAL, since = "1.11")
    // "AccessibleObject.isAccessible()" is deprecated in Java 9
    @SuppressWarnings("deprecation")
    public static <T extends Executable> T makeAccessible(T executable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.12
     */
    @API(status = INTERNAL, since = "1.12")
    // "AccessibleObject.isAccessible()" is deprecated in Java 9
    @SuppressWarnings("deprecation")
    public static Field makeAccessible(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return all classes and interfaces that can be used as assignment types
     * for instances of the specified {@link Class}, including itself.
     *
     * @param clazz the {@code Class} to look up
     * @see Class#isAssignableFrom
     */
    public static Set<Class<?>> getAllAssignmentCompatibleClasses(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void getAllAssignmentCompatibleClasses(Class<?> clazz, Set<Class<?>> result) {
        for (Class<?> current = clazz; current != null; current = current.getSuperclass()) {
            result.add(current);
            for (Class<?> interfaceClass : current.getInterfaces()) {
                if (!result.contains(interfaceClass)) {
                    getAllAssignmentCompatibleClasses(interfaceClass, result);
                }
            }
        }
    }

    /**
     * Determine if the supplied class is <em>searchable</em>: is non-null and is
     * not equal to the class reference for {@code java.lang.Object}.
     *
     * <p>This method is often used to determine if a superclass should be
     * searched but may be applicable for other use cases as well.
     * @since 1.6
     */
    private static boolean isSearchable(@Nullable Class<?> clazz) {
        return (clazz != null && clazz != Object.class);
    }

    /**
     * Get the underlying cause of the supplied {@link Throwable}.
     *
     * <p>If the supplied {@code Throwable} is an instance of
     * {@link InvocationTargetException}, this method will be invoked
     * recursively with the underlying
     * {@linkplain InvocationTargetException#getTargetException() target
     * exception}; otherwise, this method returns the supplied {@code Throwable}.
     */
    static Throwable getUnderlyingCause(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.13.2
     */
    @API(status = INTERNAL, since = "1.13.2")
    public enum CycleErrorHandling {

        THROW_EXCEPTION {

            @Override
            void handle(Class<?> clazz, Class<?> enclosing) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , ABORT_VISIT {

            @Override
            void handle(Class<?> clazz, Class<?> enclosing) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        abstract void handle(Class<?> clazz, Class<?> enclosing);
    }
}
