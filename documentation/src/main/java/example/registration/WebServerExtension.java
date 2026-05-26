/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package example.registration;

import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class WebServerExtension implements BeforeAllCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getServerUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        public Builder enableSecurity(boolean b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public WebServerExtension build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
