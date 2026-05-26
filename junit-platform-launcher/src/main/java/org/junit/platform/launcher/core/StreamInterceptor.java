/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.launcher.core;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

/**
 * @since 1.3
 */
class StreamInterceptor extends PrintStream {

    private final Deque<RewindableByteArrayOutputStream> mostRecentOutputs = new ConcurrentLinkedDeque<>();

    private final PrintStream originalStream;

    private final Consumer<PrintStream> unregisterAction;

    private final int maxNumberOfBytesPerThread;

    private final ThreadLocal<RewindableByteArrayOutputStream> output = ThreadLocal.withInitial(RewindableByteArrayOutputStream::new);

    static Optional<StreamInterceptor> registerStdout(int maxNumberOfBytesPerThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Optional<StreamInterceptor> registerStderr(int maxNumberOfBytesPerThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Optional<StreamInterceptor> register(PrintStream originalStream, Consumer<PrintStream> streamSetter, int maxNumberOfBytesPerThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StreamInterceptor(PrintStream originalStream, Consumer<PrintStream> unregisterAction, int maxNumberOfBytesPerThread) {
        super(originalStream);
        this.originalStream = originalStream;
        this.unregisterAction = unregisterAction;
        this.maxNumberOfBytesPerThread = maxNumberOfBytesPerThread;
    }

    void capture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String consume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void unregister() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(int b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(byte[] buf, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void pushToTop(RewindableByteArrayOutputStream out) {
        if (!out.equals(mostRecentOutputs.peek())) {
            mostRecentOutputs.remove(out);
            mostRecentOutputs.push(out);
        }
    }

    @Nullable
    private RewindableByteArrayOutputStream getOutput() {
        RewindableByteArrayOutputStream out = output.get();
        return out.isMarked() ? out : mostRecentOutputs.peek();
    }

    static class RewindableByteArrayOutputStream extends ByteArrayOutputStream {

        private final Deque<Integer> markedPositions = new ArrayDeque<>();

        boolean isMarked() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void mark() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String rewind() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
