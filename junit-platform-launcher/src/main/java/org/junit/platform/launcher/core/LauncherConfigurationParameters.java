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

import static java.util.stream.Collectors.joining;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.util.ClassLoaderUtils;
import org.junit.platform.commons.util.CollectionUtils;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.ConfigurationParameters;

/**
 * @since 1.0
 */
class LauncherConfigurationParameters implements ConfigurationParameters {

    private static final Logger logger = LoggerFactory.getLogger(LauncherConfigurationParameters.class);

    static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final List<ParameterProvider> providers;

    private LauncherConfigurationParameters(List<ParameterProvider> providers) {
        this.providers = providers;
    }

    @Override
    public Optional<String> get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Boolean> getBoolean(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private String getProperty(String key) {
        Preconditions.notBlank(key, "key must not be null or blank");
        return //
        providers.stream().map(//
        parameterProvider -> parameterProvider.getValue(key)).filter(//
        Objects::nonNull).//
        findFirst().orElse(null);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class Builder {

        private final Map<String, String> explicitParameters = new HashMap<>();

        private final List<String> configResources = new ArrayList<>();

        private boolean implicitProvidersEnabled = true;

        private String configFileName = ConfigurationParameters.CONFIG_FILE_NAME;

        @Nullable
        private ConfigurationParameters parentConfigurationParameters;

        private Builder() {
        }

        Builder explicitParameters(Map<String, String> parameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Builder configurationResources(List<String> configResources) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Builder enableImplicitProviders(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Builder configFileName(String configFileName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Builder parentConfigurationParameters(ConfigurationParameters parameters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        LauncherConfigurationParameters build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private interface ParameterProvider {

        @Nullable
        String getValue(String key);

        Set<String> keySet();

        static ParameterProvider explicit(Map<String, String> configParams) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static ParameterProvider systemProperties() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static ParameterProvider propertiesFile(String configFileName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static ParameterProvider inherited(ConfigurationParameters configParams) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static Properties loadClasspathResource(String configFileName) {
        Properties props = new Properties();
        try {
            URL configFileUrl = findConfigFile(configFileName);
            if (configFileUrl != null) {
                loadClasspathResource(configFileUrl, props);
            }
        } catch (Exception ex) {
            logger.warn(ex, () -> "Failed to load JUnit Platform configuration parameters from classpath resource [%s].".formatted(configFileName));
        }
        return props;
    }

    @Nullable
    private static URL findConfigFile(String configFileName) throws IOException {
        ClassLoader classLoader = ClassLoaderUtils.getDefaultClassLoader();
        List<URL> urls = Collections.list(classLoader.getResources(configFileName));
        if (urls.size() == 1) {
            return urls.get(0);
        }
        if (urls.size() > 1) {
            List<URI> resources = //
            urls.stream().map(//
            LauncherConfigurationParameters::toURI).//
            distinct().toList();
            URL configFileUrl = resources.get(0).toURL();
            if (resources.size() > 1) {
                logger.warn(() -> {
                    String formattedResourceList = //
                    Stream.//
                    concat(//
                    Stream.of(configFileUrl + " (*)"), //
                    resources.stream().skip(1).map(URI::toString)).collect(joining("\n- ", "\n- ", ""));
                    return "Discovered %d '%s' configuration files on the classpath (see below); only the first (*) will be used.%s".formatted(resources.size(), configFileName, formattedResourceList);
                });
            }
            return configFileUrl;
        }
        return null;
    }

    private static void loadClasspathResource(URL configFileUrl, Properties props) throws IOException {
        logger.config(() -> "Loading JUnit Platform configuration parameters from classpath resource [%s].".formatted(configFileUrl));
        URLConnection urlConnection = configFileUrl.openConnection();
        urlConnection.setUseCaches(false);
        try (InputStream inputStream = urlConnection.getInputStream()) {
            props.load(inputStream);
        }
    }

    private static URI toURI(URL url) {
        try {
            return url.toURI();
        } catch (URISyntaxException e) {
            throw ExceptionUtils.throwAsUncheckedException(e);
        }
    }
}
