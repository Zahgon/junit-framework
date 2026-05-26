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

import static java.util.Collections.emptyList;
import static java.util.Collections.emptyMap;
import static org.apiguardian.api.API.Status.INTERNAL;
import static org.junit.platform.engine.discovery.ClassNameFilter.STANDARD_INCLUDE_PATTERN;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apiguardian.api.API;
import org.jspecify.annotations.Nullable;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.DiscoverySelectorIdentifier;
import org.junit.platform.engine.discovery.ClassSelector;
import org.junit.platform.engine.discovery.ClasspathResourceSelector;
import org.junit.platform.engine.discovery.DirectorySelector;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.engine.discovery.FileSelector;
import org.junit.platform.engine.discovery.IterationSelector;
import org.junit.platform.engine.discovery.MethodSelector;
import org.junit.platform.engine.discovery.ModuleSelector;
import org.junit.platform.engine.discovery.PackageSelector;
import org.junit.platform.engine.discovery.UniqueIdSelector;
import org.junit.platform.engine.discovery.UriSelector;

/**
 * @since 1.10
 */
@API(status = INTERNAL, since = "1.10")
public class TestDiscoveryOptions {

    private boolean scanClasspath;

    private List<Path> additionalClasspathEntries = emptyList();

    @Nullable
    private List<Path> selectedClasspathEntries = emptyList();

    private boolean scanModulepath;

    private List<ModuleSelector> selectedModules = emptyList();

    private List<UriSelector> selectedUris = emptyList();

    private List<FileSelector> selectedFiles = emptyList();

    private List<DirectorySelector> selectedDirectories = emptyList();

    private List<PackageSelector> selectedPackages = emptyList();

    private List<ClassSelector> selectedClasses = emptyList();

    private List<MethodSelector> selectedMethods = emptyList();

    private List<ClasspathResourceSelector> selectedClasspathResources = emptyList();

    private List<IterationSelector> selectedIterations = emptyList();

    private List<UniqueIdSelector> selectedUniqueIds = emptyList();

    private List<DiscoverySelectorIdentifier> selectorIdentifiers = emptyList();

    private List<String> includedClassNamePatterns = List.of(STANDARD_INCLUDE_PATTERN);

    private List<String> excludedClassNamePatterns = emptyList();

    private List<String> includedPackages = emptyList();

    private List<String> excludedPackages = emptyList();

    private List<String> includedMethodNamePatterns = emptyList();

    private List<String> excludedMethodNamePatterns = emptyList();

    private List<String> includedEngines = emptyList();

    private List<String> excludedEngines = emptyList();

    private List<String> includedTagExpressions = emptyList();

    private List<String> excludedTagExpressions = emptyList();

    private List<String> configurationParametersResources = emptyList();

    private Map<String, String> configurationParameters = emptyMap();

    public boolean isScanModulepath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScanModulepath(boolean scanModulepath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isScanClasspath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScanClasspath(boolean scanClasspath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Path> getExistingAdditionalClasspathEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Path> getAdditionalClasspathEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAdditionalClasspathEntries(List<Path> additionalClasspathEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public List<Path> getSelectedClasspathEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedClasspathEntries(@Nullable List<Path> selectedClasspathEntries) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<UriSelector> getSelectedUris() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedUris(List<UriSelector> selectedUris) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FileSelector> getSelectedFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedFiles(List<FileSelector> selectedFiles) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DirectorySelector> getSelectedDirectories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedDirectories(List<DirectorySelector> selectedDirectories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ModuleSelector> getSelectedModules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedModules(List<ModuleSelector> selectedModules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PackageSelector> getSelectedPackages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedPackages(List<PackageSelector> selectedPackages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ClassSelector> getSelectedClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedClasses(List<ClassSelector> selectedClasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MethodSelector> getSelectedMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedMethods(List<MethodSelector> selectedMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ClasspathResourceSelector> getSelectedClasspathResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedClasspathResources(List<ClasspathResourceSelector> selectedClasspathResources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IterationSelector> getSelectedIterations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedIterations(List<IterationSelector> selectedIterations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<UniqueIdSelector> getSelectedUniqueIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedUniqueId(List<UniqueIdSelector> selectedUniqueIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DiscoverySelectorIdentifier> getSelectorIdentifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectorIdentifiers(List<DiscoverySelectorIdentifier> selectorIdentifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<DiscoverySelector> getExplicitSelectors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getIncludedClassNamePatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludedClassNamePatterns(List<String> includedClassNamePatterns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludedClassNamePatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludedClassNamePatterns(List<String> excludedClassNamePatterns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getIncludedPackages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludedPackages(List<String> includedPackages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludedPackages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludedPackages(List<String> excludedPackages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getIncludedMethodNamePatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludedMethodNamePatterns(List<String> includedMethodNamePatterns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludedMethodNamePatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludedMethodNamePatterns(List<String> excludedMethodNamePatterns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getIncludedEngines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludedEngines(List<String> includedEngines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludedEngines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludedEngines(List<String> excludedEngines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getIncludedTagExpressions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIncludedTagExpressions(List<String> includedTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExcludedTagExpressions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExcludedTagExpressions(List<String> excludedTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getConfigurationParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConfigurationParameters(Map<String, String> configurationParameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getConfigurationParametersResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TestDiscoveryOptions setConfigurationParametersResources(List<String> configurationParametersResources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
