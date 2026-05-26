/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.console.command;

import java.util.Optional;
import org.junit.platform.commons.util.PackageUtils;
import picocli.CommandLine;

class ManifestVersionProvider implements CommandLine.IVersionProvider {

    public static Optional<String> getImplementationVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
