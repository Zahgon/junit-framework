/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.console.options;

import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClasspathResource;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectDirectory;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectFile;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectMethod;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectModule;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectPackage;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectUniqueId;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectUri;
import java.net.URI;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.util.ResourceUtils;
import org.junit.platform.engine.DiscoverySelectorIdentifier;
import org.junit.platform.engine.discovery.ClassSelector;
import org.junit.platform.engine.discovery.ClasspathResourceSelector;
import org.junit.platform.engine.discovery.DirectorySelector;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.engine.discovery.FilePosition;
import org.junit.platform.engine.discovery.FileSelector;
import org.junit.platform.engine.discovery.IterationSelector;
import org.junit.platform.engine.discovery.MethodSelector;
import org.junit.platform.engine.discovery.ModuleSelector;
import org.junit.platform.engine.discovery.PackageSelector;
import org.junit.platform.engine.discovery.UniqueIdSelector;
import org.junit.platform.engine.discovery.UriSelector;
import picocli.CommandLine.ITypeConverter;

class SelectorConverter {

    static class Module implements ITypeConverter<ModuleSelector> {

        @Override
        public ModuleSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Uri implements ITypeConverter<UriSelector> {

        @Override
        public UriSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class File implements ITypeConverter<FileSelector> {

        @Override
        public FileSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Directory implements ITypeConverter<DirectorySelector> {

        @Override
        public DirectorySelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("JavaLangClash")
    static class Package implements ITypeConverter<PackageSelector> {

        @Override
        public PackageSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("JavaLangClash")
    static class Class implements ITypeConverter<ClassSelector> {

        @Override
        public ClassSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Method implements ITypeConverter<MethodSelector> {

        @Override
        public MethodSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ClasspathResource implements ITypeConverter<ClasspathResourceSelector> {

        @Override
        public ClasspathResourceSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Iteration implements ITypeConverter<IterationSelector> {

        @Override
        public IterationSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class UniqueId implements ITypeConverter<UniqueIdSelector> {

        @Override
        public UniqueIdSelector convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Identifier implements ITypeConverter<DiscoverySelectorIdentifier> {

        @Override
        public DiscoverySelectorIdentifier convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
