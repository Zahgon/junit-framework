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

import static java.util.Collections.emptySet;
import static org.apiguardian.api.API.Status.STABLE;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestSource;
import org.junit.platform.engine.TestTag;
import org.junit.platform.engine.UniqueId;

/**
 * Abstract base implementation of {@link TestDescriptor} that may be used by
 * custom {@link org.junit.platform.engine.TestEngine TestEngines}.
 *
 * <p>Subclasses should provide a {@link TestSource} in their constructor, if
 * possible, and override {@link #getTags()}, if appropriate.
 *
 * @since 1.0
 */
@API(status = STABLE, since = "1.0")
public abstract class AbstractTestDescriptor implements TestDescriptor {

    /**
     * The Unicode replacement character, often displayed as a black diamond with
     * a white question mark in it: {@value}
     */
    private static final String UNICODE_REPLACEMENT_CHARACTER = "\uFFFD";

    private final UniqueId uniqueId;

    private final String displayName;

    @Nullable
    private final TestSource source;

    @Nullable
    private TestDescriptor parent;

    /**
     * The synchronized set of children associated with this {@code TestDescriptor}.
     *
     * <p>This set is used in methods such as {@link #addChild(TestDescriptor)},
     * {@link #removeChild(TestDescriptor)}, {@link #removeFromHierarchy()}, and
     * {@link #findByUniqueId(UniqueId)}, and an immutable copy of this set is
     * returned by {@link #getChildren()}.
     *
     * <p>If a subclass overrides any of the methods related to children, this
     * set should be used instead of a set local to the subclass.
     */
    protected final Set<TestDescriptor> children = Collections.synchronizedSet(new LinkedHashSet<>(16));

    /**
     * Create a new {@code AbstractTestDescriptor} with the supplied
     * {@link UniqueId} and display name.
     *
     * <p>As of JUnit 6.0, ISO control characters in the provided display name
     * will be replaced. See {@link #AbstractTestDescriptor(UniqueId, String, TestSource)}
     * for details.
     *
     * @param uniqueId the unique ID of this {@code TestDescriptor}; never
     * {@code null}
     * @param displayName the display name for this {@code TestDescriptor};
     * never {@code null} or blank
     * @see #AbstractTestDescriptor(UniqueId, String, TestSource)
     */
    protected AbstractTestDescriptor(UniqueId uniqueId, String displayName) {
        this(uniqueId, displayName, null);
    }

    /**
     * Create a new {@code AbstractTestDescriptor} with the supplied
     * {@link UniqueId}, display name, and source.
     *
     * <p>As of JUnit 6.0, ISO control characters in the provided display name
     * will be replaced according to the following table.
     *
     * <table class="plain">
     * <caption>Control Character Replacement</caption>
     * <tr><th> Original                </th><th> Replacement  </th><th> Description                                 </th></tr>
     * <tr><td> {@code \r}              </td><td> {@code <CR>} </td><td> Textual representation of a carriage return </td></tr>
     * <tr><td> {@code \n}              </td><td> {@code <LF>} </td><td> Textual representation of a line feed       </td></tr>
     * <tr><td> Other control character </td><td> &#xFFFD;     </td><td> Unicode replacement character (U+FFFD)      </td></tr>
     * </table>
     *
     * @param uniqueId the unique ID of this {@code TestDescriptor}; never
     * {@code null}
     * @param displayName the display name for this {@code TestDescriptor};
     * never {@code null} or blank
     * @param source the source of the test or container described by this
     * {@code TestDescriptor}; can be {@code null}
     * @see #AbstractTestDescriptor(UniqueId, String)
     */
    protected AbstractTestDescriptor(UniqueId uniqueId, String displayName, @Nullable TestSource source) {
        this.uniqueId = Preconditions.notNull(uniqueId, "UniqueId must not be null");
        this.displayName = replaceControlCharacters(Preconditions.notBlank(displayName, "displayName must not be null or blank"));
        this.source = source;
    }

    @Override
    public final UniqueId getUniqueId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<TestTag> getTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<TestSource> getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Optional<TestDescriptor> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void setParent(@Nullable TestDescriptor parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Set<? extends TestDescriptor> getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addChild(TestDescriptor child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeChild(TestDescriptor child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeFromHierarchy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void orderChildren(UnaryOperator<List<TestDescriptor>> orderer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<? extends TestDescriptor> findByUniqueId(UniqueId uniqueId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("EqualsGetClass")
    public final boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String replaceControlCharacters(String text) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            builder.append(replaceControlCharacter(text.charAt(i)));
        }
        return builder.toString();
    }

    private static String replaceControlCharacter(char ch) {
        return switch(ch) {
            case '\r' ->
                "<CR>";
            case '\n' ->
                "<LF>";
            default ->
                Character.isISOControl(ch) ? UNICODE_REPLACEMENT_CHARACTER : String.valueOf(ch);
        };
    }
}
