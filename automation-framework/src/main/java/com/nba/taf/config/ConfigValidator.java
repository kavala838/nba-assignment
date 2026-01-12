package com.nba.taf.config;

public final class ConfigValidator {
    private ConfigValidator() {}

    public static void validate(Config cfg) {
        if (cfg.execution.remote && (cfg.execution.gridUrl == null || cfg.execution.gridUrl.isBlank())) {
            throw new IllegalArgumentException("remote=true but gridUrl is empty. Provide -DgridUrl=...");
        }
        String b = cfg.execution.browser == null ? "" : cfg.execution.browser.toLowerCase();
        if (!(b.equals("chrome") || b.equals("firefox") || b.equals("edge"))) {
            throw new IllegalArgumentException("unsupported browser: " + cfg.execution.browser + " (use chrome|firefox|edge)");
        }
    }
}
