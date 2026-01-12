package com.nba.taf.util;

import com.nba.taf.runtime.Contexts;

public final class Urls {
    private Urls() {}

    public static String base() {
        String env = System.getProperty("env", "qa");
        var cfg = Contexts.run().cfg;

        if (cfg.baseUrl == null || !cfg.baseUrl.containsKey(env)) {
            throw new IllegalStateException("baseUrl isnt configured for env=" + env);
        }
        return cfg.baseUrl.get(env);
    }
}
