/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.engine;

import static org.apiguardian.api.API.Status.STABLE;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.ObjectStreamField;
import java.io.Serial;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ToStringBuilder;

/**
 * {@code UniqueId} encapsulates the creation, parsing, and display of unique IDs
 * for {@link TestDescriptor TestDescriptors}.
 *
 * <p>Instances of this class have value semantics and are immutable.
 *
 * @since 1.0
 */
@API(status = STABLE, since = "1.0")
public final class UniqueId implements Cloneable, Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Serial
    @SuppressWarnings("UnusedVariable")
    private static final ObjectStreamField[] serialPersistentFields = ObjectStreamClass.lookup(SerializedForm.class).getFields();

    private static final String ENGINE_SEGMENT_TYPE = "engine";

    /**
     * Parse a {@code UniqueId} from the supplied string representation using the
     * default format.
     *
     * @param uniqueId the string representation to parse; never {@code null} or blank
     * @return a properly constructed {@code UniqueId}
     * @throws JUnitException if the string cannot be parsed
     */
    public static UniqueId parse(String uniqueId) throws JUnitException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create an engine's unique ID from its {@code engineId} using the default
     * format.
     *
     * <p>The engine ID will be stored in a {@link Segment} with
     * {@link Segment#getType type} {@code "engine"}.
     *
     * @param engineId the engine ID; never {@code null} or blank
     * @see #root(String, String)
     */
    public static UniqueId forEngine(String engineId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a root unique ID from the supplied {@code segmentType} and
     * {@code value} using the default format.
     *
     * @param segmentType the segment type; never {@code null} or blank
     * @param value the value; never {@code null} or blank
     * @see #forEngine(String)
     */
    public static UniqueId root(String segmentType, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "serial", "RedundantSuppression" })
    private List<Segment> /* final */
    segments;

    // lazily computed
    private transient int hashCode;

    // lazily computed
    @Nullable
    private transient SoftReference<String> toString;

    private UniqueId(Segment segment) {
        this(List.of(segment));
    }

    /**
     * Initialize a {@code UniqueId} instance.
     */
    UniqueId(List<Segment> segments) {
        this.segments = List.copyOf(segments);
    }

    Optional<Segment> getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the engine ID stored in this {@code UniqueId}, if available.
     *
     * @see #forEngine(String)
     */
    public Optional<String> getEngineId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the immutable list of {@linkplain Segment segments} that make up this
     * {@code UniqueId}.
     */
    public List<Segment> getSegments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a new {@code UniqueId} by appending a new {@link Segment}, based
     * on the supplied {@code segmentType} and {@code value}, to the end of this
     * {@code UniqueId}.
     *
     * <p>This {@code UniqueId} will not be modified.
     *
     * <p>Neither the {@code segmentType} nor the {@code value} may contain any
     * of the special characters used for constructing the string representation
     * of this {@code UniqueId}.
     *
     * @param segmentType the type of the segment; never {@code null} or blank
     * @param value the value of the segment; never {@code null} or blank
     */
    public UniqueId append(String segmentType, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a new {@code UniqueId} by appending a new {@link Segment} to
     * the end of this {@code UniqueId}.
     *
     * <p>This {@code UniqueId} will not be modified.
     *
     * @param segment the segment to be appended; never {@code null}
     *
     * @since 1.1
     */
    @API(status = STABLE, since = "1.1")
    public UniqueId append(Segment segment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a new {@code UniqueId} by appending a new {@link Segment}, based
     * on the supplied {@code engineId}, to the end of this {@code UniqueId}.
     *
     * <p>This {@code UniqueId} will not be modified.
     *
     * <p>The engine ID will be stored in a {@link Segment} with
     * {@link Segment#getType type} {@value #ENGINE_SEGMENT_TYPE}.
     *
     * @param engineId the engine ID; never {@code null} or blank
     *
     * @since 1.8
     */
    @API(status = STABLE, since = "1.10")
    public UniqueId appendEngine(String engineId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine if the supplied {@code UniqueId} is a prefix for this
     * {@code UniqueId}.
     *
     * @param potentialPrefix the {@code UniqueId} to be checked; never {@code null}
     *
     * @since 1.1
     */
    @API(status = STABLE, since = "1.1")
    public boolean hasPrefix(UniqueId potentialPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a new {@code UniqueId} and removing the last {@link Segment} of
     * this {@code UniqueId}.
     *
     * <p>This {@code UniqueId} will not be modified.
     *
     * @return a new {@code UniqueId}; never {@code null}
     * @throws org.junit.platform.commons.PreconditionViolationException
     * if this {@code UniqueId} contains a single segment
     * @since 1.5
     */
    @API(status = STABLE, since = "1.5")
    public UniqueId removeLastSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the last {@link Segment} of this {@code UniqueId}.
     *
     * @return the last {@code Segment}; never {@code null}
     * @since 1.5
     */
    @API(status = STABLE, since = "1.5")
    public Segment getLastSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Serial
    private void writeObject(ObjectOutputStream s) throws IOException {
        SerializedForm serializedForm = new SerializedForm(this);
        serializedForm.serialize(s);
    }

    @Serial
    private void readObject(ObjectInputStream s) throws ClassNotFoundException, IOException {
        SerializedForm serializedForm = SerializedForm.deserialize(s);
        segments = serializedForm.segments;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate the unique, formatted string representation of this {@code UniqueId}
     * using the configured {@link UniqueIdFormat}.
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A segment of a {@link UniqueId} comprises a <em>type</em> and a
     * <em>value</em>.
     */
    @API(status = STABLE, since = "1.0")
    public static final class Segment implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;

        private final String type;

        private final String value;

        /**
         * Create a new {@code Segment} using the supplied {@code type} and
         * {@code value}.
         *
         * @param type the type of this segment
         * @param value the value of this segment
         */
        Segment(String type, String value) {
            Preconditions.notBlank(type, "type must not be null or blank");
            Preconditions.notBlank(value, "value must not be null or blank");
            this.type = type;
            this.value = value;
        }

        /**
         * Get the type of this segment.
         */
        public String getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Get the value of this segment.
         */
        public String getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents the serialized output of {@code UniqueId}. The fields on this
     * class match the fields that {@code UniqueId} had prior to 6.1.
     */
    private static final class SerializedForm implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;

        @SuppressWarnings({ "serial", "RedundantSuppression" })
        private final List<Segment> // always used with serializable implementation (List.copyOf())
        segments;

        private final UniqueIdFormat uniqueIdFormat;

        SerializedForm(UniqueId uniqueId) {
            this.segments = uniqueId.segments;
            this.uniqueIdFormat = UniqueIdFormat.getDefault();
        }

        @SuppressWarnings("unchecked")
        private SerializedForm(ObjectInputStream.GetField fields) throws IOException, ClassNotFoundException {
            this.segments = (List<Segment>) fields.get("segments", null);
            this.uniqueIdFormat = UniqueIdFormat.getDefault();
        }

        void serialize(ObjectOutputStream s) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static SerializedForm deserialize(ObjectInputStream s) throws IOException, ClassNotFoundException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
