/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine.discovery;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.apiguardian.api.API.Status.MAINTAINED;
import static org.apiguardian.api.API.Status.STABLE;
import java.util.Objects;
import java.util.Optional;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.function.Try;
import org.junit.platform.commons.support.ReflectionSupport;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.DiscoverySelectorIdentifier;

/**
 * A {@link DiscoverySelector} that selects a {@link Class} or class name so
 * that {@link org.junit.platform.engine.TestEngine TestEngines} can discover
 * tests or containers based on classes.
 *
 * <p>If a Java {@link Class} reference is provided, the selector will return
 * that {@code Class} and its class name accordingly. If a class name is
 * provided, the selector will only attempt to lazily load the {@link Class}
 * if {@link #getJavaClass()} is invoked.
 *
 * <p>In this context, Java {@link Class} means anything that can be referenced
 * as a {@link Class} on the JVM &mdash; for example, classes from other JVM
 * languages such Groovy, Scala, etc.
 *
 * @since 1.0
 * @see DiscoverySelectors#selectClass(String)
 * @see DiscoverySelectors#selectClass(Class)
 * @see org.junit.platform.engine.support.descriptor.ClassSource
 */
@API(status = STABLE, since = "1.0")
public final class ClassSelector implements DiscoverySelector {

    @Nullable
    private final ClassLoader classLoader;

    private final String className;

    @Nullable
    private Class<?> javaClass;

    ClassSelector(@Nullable ClassLoader classLoader, String className) {
        this.className = className;
        this.classLoader = classLoader;
    }

    ClassSelector(Class<?> javaClass) {
        this.className = javaClass.getName();
        this.classLoader = javaClass.getClassLoader();
        this.javaClass = javaClass;
    }

    /**
     * Get the {@link ClassLoader} used to load the selected class.
     *
     * @return the {@code ClassLoader}; potentially {@code null}
     * @since 1.10
     */
    @API(status = MAINTAINED, since = "1.13.3")
    @Nullable
    public ClassLoader getClassLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the selected class name.
     */
    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the selected {@link Class}.
     *
     * <p>If the {@link Class} was not provided, but only the name, this method
     * attempts to lazily load the {@link Class} based on its name and throws a
     * {@link PreconditionViolationException} if the class cannot be loaded.
     */
    public Class<?> getJavaClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.3
     */
    @API(status = STABLE, since = "1.3")
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.3
     */
    @API(status = STABLE, since = "1.3")
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<DiscoverySelectorIdentifier> toIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The {@link DiscoverySelectorIdentifierParser} for {@link ClassSelector
     * ClassSelectors}.
     */
    @API(status = INTERNAL, since = "1.11")
    public static class IdentifierParser implements DiscoverySelectorIdentifierParser {

        private static final String PREFIX = "class";

        public IdentifierParser() {
        }

        @Override
        public String getPrefix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<ClassSelector> parse(DiscoverySelectorIdentifier identifier, Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
