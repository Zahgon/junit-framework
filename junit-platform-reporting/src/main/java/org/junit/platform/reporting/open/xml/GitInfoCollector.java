/*
 * Copyright 2015-2026 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */
package org.junit.platform.reporting.open.xml;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.commons.util.StringUtils;

/**
 * @since 1.13.2
 */
interface GitInfoCollector {

    static Optional<GitInfoCollector> get(Path workingDir) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Optional<String> getOriginUrl();

    Optional<String> getBranch();

    Optional<String> getCommitHash();

    Optional<String> getStatus();

    class CliGitInfoCollector implements GitInfoCollector {

        private static final String ALLOWED_USERNAME = "git";

        private static final String USER_INFO_REPLACEMENT = "***";

        private static final String USER_INFO_SEPARATOR = "@";

        private final ProcessExecutor executor;

        CliGitInfoCollector(ProcessExecutor executor) {
            this.executor = executor;
        }

        @Override
        public Optional<String> getOriginUrl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<String> getBranch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<String> getCommitHash() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Optional<String> getStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Optional<String> obfuscateUserInfo(GitUrl gitUrl) {
            try {
                if (gitUrl.uri.getUserInfo() != null) {
                    URI newUri = new URI(gitUrl.uri.getScheme(), USER_INFO_REPLACEMENT, gitUrl.uri.getHost(), gitUrl.uri.getPort(), gitUrl.uri.getPath(), gitUrl.uri.getQuery(), gitUrl.uri.getFragment());
                    return Optional.of(newUri.toString().substring(gitUrl.addedPrefix.length()));
                }
                if (gitUrl.uri.getAuthority() != null && gitUrl.uri.getAuthority().contains(USER_INFO_SEPARATOR)) {
                    String oldAuthority = gitUrl.uri.getAuthority();
                    String[] parts = oldAuthority.split(USER_INFO_SEPARATOR, 2);
                    if (!ALLOWED_USERNAME.equals(parts[0])) {
                        String newAuthority = USER_INFO_REPLACEMENT + USER_INFO_SEPARATOR + parts[1];
                        URI newUri = new URI(gitUrl.uri.getScheme(), newAuthority, gitUrl.uri.getPath(), gitUrl.uri.getQuery(), gitUrl.uri.getFragment());
                        return Optional.of(newUri.toString().substring(gitUrl.addedPrefix.length()));
                    }
                }
                return Optional.of(gitUrl.rawValue);
            } catch (URISyntaxException e) {
                return Optional.empty();
            }
        }

        private Optional<GitUrl> toGitUrl(String remoteUrl) {
            try {
                return Optional.of(new GitUrl(remoteUrl, new URI(remoteUrl), ""));
            } catch (URISyntaxException ex) {
                try {
                    return Optional.of(new GitUrl(remoteUrl, new URI("ssh://" + remoteUrl), "ssh://"));
                } catch (URISyntaxException ignore) {
                    return Optional.empty();
                }
            }
        }
    }

    class ProcessExecutor {

        private final Path workingDir;

        ProcessExecutor(Path workingDir) {
            this.workingDir = workingDir;
        }

        Optional<String> exec(String... args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static BufferedReader newBufferedReader(InputStream stream) {
            return new BufferedReader(new InputStreamReader(stream, Charset.defaultCharset()));
        }

        private Process startProcess(String[] command) {
            Process process;
            try {
                process = new ProcessBuilder().directory(workingDir.toFile()).command(command).start();
            } catch (IOException e) {
                throw new UncheckedIOException("Failed to start process", e);
            }
            return process;
        }

        private static void readAllChars(Reader reader, BiConsumer<char[], Integer> consumer) throws IOException {
            char[] buffer = new char[1024];
            int numChars;
            while ((numChars = reader.read(buffer)) != -1) {
                consumer.accept(buffer, numChars);
            }
        }

        private static String trimAtEnd(StringBuilder value) {
            int endIndex = value.length();
            for (int i = value.length() - 1; i >= 0; i--) {
                if (Character.isWhitespace(value.charAt(i))) {
                    endIndex--;
                    break;
                }
            }
            return value.substring(0, endIndex);
        }
    }

    class GitUrl {

        private final String rawValue;

        private final URI uri;

        private final String addedPrefix;

        GitUrl(String rawValue, URI uri, String addedPrefix) {
            this.rawValue = rawValue;
            this.uri = uri;
            this.addedPrefix = addedPrefix;
        }
    }
}
