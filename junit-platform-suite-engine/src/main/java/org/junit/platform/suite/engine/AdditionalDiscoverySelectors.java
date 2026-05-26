/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.suite.engine;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.StringUtils;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.discovery.ClasspathResourceSelector;
import org.junit.platform.engine.discovery.DirectorySelector;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.engine.discovery.FilePosition;
import org.junit.platform.engine.discovery.FileSelector;
import org.junit.platform.engine.discovery.ModuleSelector;
import org.junit.platform.engine.discovery.PackageSelector;
import org.junit.platform.engine.discovery.UriSelector;

/**
 * @since 1.8
 */
class AdditionalDiscoverySelectors {

    static List<UriSelector> selectUris(String... uris) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<DirectorySelector> selectDirectories(String... paths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<PackageSelector> selectPackages(String... packageNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<ModuleSelector> selectModules(String... moduleNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static FileSelector selectFile(String path, int line, int column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ClasspathResourceSelector selectClasspathResource(String classpathResourceName, int line, int column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<? extends DiscoverySelector> parseIdentifiers(String[] identifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> Stream<T> uniqueStreamOf(T[] elements) {
        return Arrays.stream(elements).distinct();
    }

    private AdditionalDiscoverySelectors() {
    }
}
