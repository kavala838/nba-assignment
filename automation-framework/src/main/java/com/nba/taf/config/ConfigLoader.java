package com.nba.taf.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.nba.taf.util.Resources;

public final class ConfigLoader {
    private ConfigLoader() {}

    private static final ObjectMapper MAPPER = new ObjectMapper(new YAMLFactory())
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public static Config load(String productConfigResourcePath) {
        Config cfg = new Config();

        Config defaults = tryReadYaml("defaults.yaml");
        if (defaults != null) applyOverlay(cfg, defaults);

        if (productConfigResourcePath != null && !productConfigResourcePath.isBlank()) {
            Config product = tryReadYaml(productConfigResourcePath.trim());
            if (product != null) applyOverlay(cfg, product);
        }

        applySystemOverrides(cfg);

        ConfigValidator.validate(cfg);
        return cfg;
    }

    private static Config tryReadYaml(String classpathResource) {
        try {
            byte[] bytes = Resources.readClasspathBytes(classpathResource);
            return MAPPER.readValue(bytes, Config.class);
        } catch (Exception e) {
            return null;
        }
    }

    private static void applyOverlay(Config to, Config from) {
        if (from == null) return;

        if (from.product != null) to.product = from.product;
        if (from.baseUrl != null) to.baseUrl = from.baseUrl;

        if (from.execution != null) to.execution = from.execution;
        if (from.timeouts != null) to.timeouts = from.timeouts;
        if (from.artifacts != null) to.artifacts = from.artifacts;
        if (from.reporting != null) to.reporting = from.reporting;
        if (from.capabilities != null) to.capabilities = from.capabilities;
    }

    private static void applySystemOverrides(Config cfg) {
        if (cfg.execution == null) cfg.execution = new Config.Execution();

        String browser = System.getProperty("browser");
        if (browser != null && !browser.isBlank()) cfg.execution.browser = browser;

        String headless = System.getProperty("headless");
        if (headless != null && !headless.isBlank()) cfg.execution.headless = Boolean.parseBoolean(headless);

        String remote = System.getProperty("remote");
        if (remote != null && !remote.isBlank()) cfg.execution.remote = Boolean.parseBoolean(remote);

        String gridUrl = System.getProperty("gridUrl");
        if (gridUrl != null && !gridUrl.isBlank()) cfg.execution.gridUrl = gridUrl;
    }
}
