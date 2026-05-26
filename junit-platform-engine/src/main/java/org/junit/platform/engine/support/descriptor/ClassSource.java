/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine.support.descriptor;

import static org.apiguardian.api.API.Status.STABLE;
import java.io.Serial;
import java.net.URI;
import java.util.Objects;
import java.util.Optional;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.support.ReflectionSupport;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.TestSource;

/**
 * Class based {@link org.junit.platform.engine.TestSource TestSource} with
 * an optional {@linkplain FilePosition file position}.
 *
 * <p>If a Java {@link Class} reference is provided, the {@code ClassSource}
 * will contain that {@code Class} and its class name accordingly. If a class
 * name is provided, the {@code ClassSource} will contain the class name and
 * will only attempt to lazily load the {@link Class} if {@link #getJavaClass()}
 * is invoked.
 *
 * <p>In this context, Java {@link Class} means anything that can be referenced
 * as a {@link Class} on the JVM &mdash; for example, classes from other JVM
 * languages such Groovy, Scala, etc.
 *
 * @since 1.0
 * @see org.junit.platform.engine.discovery.ClassSelector
 */
@API(status = STABLE, since = "1.0")
public final class ClassSource implements TestSource {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * {@link URI} {@linkplain URI#getScheme() scheme} for class sources: {@value}
     *
     * @since 1.8
     */
    @API(status = STABLE, since = "1.8")
    public static final String CLASS_SCHEME = "class";

    /**
     * Create a new {@code ClassSource} using the supplied class name.
     *
     * @param className the class name; must not be {@code null} or blank
     */
    public static ClassSource from(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@code ClassSource} using the supplied class name and
     * {@linkplain FilePosition file position}.
     *
     * @param className the class name; must not be {@code null} or blank
     * @param filePosition the position in the source file; may be {@code null}
     */
    public static ClassSource from(String className, @Nullable FilePosition filePosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@code ClassSource} using the supplied {@linkplain Class class}.
     *
     * @param javaClass the Java class; must not be {@code null}
     */
    public static ClassSource from(Class<?> javaClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@code ClassSource} using the supplied {@linkplain Class class}
     * and {@linkplain FilePosition file position}.
     *
     * @param javaClass the Java class; must not be {@code null}
     * @param filePosition the position in the Java source file; may be {@code null}
     */
    public static ClassSource from(Class<?> javaClass, FilePosition filePosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@code ClassSource} from the supplied {@link URI}.
     *
     * <p>URIs should be formatted as {@code class:fully.qualified.class.Name}.
     * The {@linkplain URI#getQuery() query} component of the {@code URI}, if
     * present, will be used to retrieve the {@link FilePosition} via
     * {@link FilePosition#fromQuery(String)}. For example, line 42 and column
     * 13 can be referenced in class {@code org.example.MyType} via the following
     * URI: {@code class:com.example.MyType?line=42&column=13}. The URI fragment,
     * if present, will be ignored.
     *
     * @param uri the {@code URI} for the class source; never {@code null}
     * @return a new {@code ClassSource}; never {@code null}
     * @throws PreconditionViolationException if the supplied {@code URI} is
     * {@code null}, if the scheme of the supplied {@code URI} is not equal
     * to the {@link #CLASS_SCHEME}, or if the specified class name is empty
     * @since 1.8
     * @see #CLASS_SCHEME
     */
    @API(status = STABLE, since = "1.8")
    public static ClassSource from(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String className;

    @Nullable
    private final FilePosition filePosition;

    @Nullable
    private Class<?> javaClass;

    private ClassSource(String className) {
        this(className, null);
    }

    private ClassSource(String className, @Nullable FilePosition filePosition) {
        this.className = Preconditions.notBlank(className, "Class name must not be null or blank");
        this.filePosition = filePosition;
    }

    private ClassSource(Class<?> javaClass) {
        this(javaClass, null);
    }

    private ClassSource(Class<?> javaClass, @Nullable FilePosition filePosition) {
        this.javaClass = Preconditions.notNull(javaClass, "Class must not be null");
        this.className = this.javaClass.getName();
        this.filePosition = filePosition;
    }

    /**
     * Get the class name of this source.
     *
     * @see #getJavaClass()
     * @see #getPosition()
     */
    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the {@linkplain Class Java class} of this source.
     *
     * <p>If the {@link Class} was not provided, but only the name, this method
     * attempts to lazily load the {@link Class} based on its name and throws a
     * {@link PreconditionViolationException} if the class cannot be loaded.
     *
     * @see #getClassName()
     * @see #getPosition()
     */
    public Class<?> getJavaClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the {@linkplain FilePosition position} in the source file for
     * the associated {@linkplain #getClassName class}, if available.
     *
     * @see #getClassName()
     * @see #getJavaClass()
     */
    public Optional<FilePosition> getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
