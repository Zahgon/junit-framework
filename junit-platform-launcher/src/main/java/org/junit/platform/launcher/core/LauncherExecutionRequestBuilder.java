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

import static java.util.Objects.requireNonNullElseGet;
import static org.apiguardian.api.API.Status.MAINTAINED;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.engine.CancellationToken;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.LauncherExecutionRequest;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestPlan;

/**
 * The {@code LauncherExecutionRequestBuilder} provides a light-weight DSL for
 * generating a {@link LauncherExecutionRequest}.
 *
 * <h2>Example</h2>
 *
 * <pre class="code">
 * import static org.junit.platform.engine.discovery.DiscoverySelectors.selectPackage;
 * import static org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder.discoveryRequest;
 * import static org.junit.platform.launcher.core.LauncherExecutionRequestBuilder.executionRequest;
 *
 * import org.junit.platform.engine.CancellationToken;
 * import org.junit.platform.launcher.LauncherDiscoveryRequest;
 * import org.junit.platform.launcher.LauncherExecutionRequest;
 * import org.junit.platform.launcher.TestExecutionListener;
 *
 * TestExecutionListener listener = ...
 * CancellationToken cancellationToken = CancellationToken.create();
 *
 * LauncherDiscoveryRequest discoveryRequest = discoveryRequest()
 *    .selectors(selectPackage("org.example.user"))
 *    .build();
 *
 * LauncherExecutionRequest executionRequest = executionRequest(discoveryRequest)
 *    .listeners(listener)
 *    .cancellationToken(cancellationToken)
 *    .build();</pre>
 *
 * @since 6.0
 * @see LauncherExecutionRequest
 * @see LauncherDiscoveryRequestBuilder
 */
@API(status = MAINTAINED, since = "6.0")
public final class LauncherExecutionRequestBuilder {

    /**
     * Create a new {@code LauncherExecutionRequestBuilder} from the supplied
     * {@link LauncherDiscoveryRequest}.
     *
     * @return a new builder
     * @see #executionRequest(LauncherDiscoveryRequest)
     */
    public static LauncherExecutionRequestBuilder request(LauncherDiscoveryRequest discoveryRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@code LauncherExecutionRequestBuilder} from the supplied
     * {@link LauncherDiscoveryRequest}.
     *
     * <p>This method is an <em>alias</em> for {@link #request(LauncherDiscoveryRequest)}
     * and is intended to be used when statically imported &mdash; for example, via:
     * {@code import static org.junit.platform.launcher.core.LauncherExecutionRequestBuilder.executionRequest;}
     *
     * @return a new builder
     * @see #request(LauncherDiscoveryRequest)
     */
    public static LauncherExecutionRequestBuilder executionRequest(LauncherDiscoveryRequest discoveryRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@code LauncherExecutionRequestBuilder} from the supplied
     * {@link TestPlan}.
     *
     * @return a new builder
     * @see #executionRequest(TestPlan)
     */
    public static LauncherExecutionRequestBuilder request(TestPlan testPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a new {@code LauncherExecutionRequestBuilder} from the supplied
     * {@link TestPlan}.
     *
     * <p>This method is an <em>alias</em> for {@link #request(TestPlan)}
     * and is intended to be used when statically imported &mdash; for example, via:
     * {@code import static org.junit.platform.launcher.core.LauncherExecutionRequestBuilder.executionRequest;}
     *
     * @return a new builder
     * @see #request(TestPlan)
     */
    public static LauncherExecutionRequestBuilder executionRequest(TestPlan testPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private final LauncherDiscoveryRequest discoveryRequest;

    @Nullable
    private final TestPlan testPlan;

    private final Collection<TestExecutionListener> executionListeners = new ArrayList<>();

    @Nullable
    private CancellationToken cancellationToken;

    private LauncherExecutionRequestBuilder(@Nullable LauncherDiscoveryRequest discoveryRequest, @Nullable TestPlan testPlan) {
        this.discoveryRequest = discoveryRequest;
        this.testPlan = testPlan;
    }

    /**
     * Add all supplied execution listeners to the request.
     *
     * @param listeners the {@code TestExecutionListener} to add; never
     * {@code null}
     * @return this builder for method chaining
     * @see TestExecutionListener
     */
    public LauncherExecutionRequestBuilder listeners(TestExecutionListener... listeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set the cancellation token for the request.
     *
     * @param cancellationToken the {@code CancellationToken} to use; never
     * {@code null}.
     * @return this builder for method chaining
     * @see CancellationToken
     */
    public LauncherExecutionRequestBuilder cancellationToken(CancellationToken cancellationToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the {@link LauncherExecutionRequest} that has been configured via
     * this builder.
     */
    public LauncherExecutionRequest build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
