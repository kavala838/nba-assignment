package com.nba.taf.config;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Config {

    public Product product = new Product();

    public Map<String, String> baseUrl;

    public Execution execution = new Execution();
    public Timeouts timeouts = new Timeouts();
    public Artifacts artifacts = new Artifacts();
    public Reporting reporting = new Reporting();

    public Map<String, Object> capabilities;



    public static class Product {
        public String name = "unknown";
    }

    public static class Execution {
        public String browser = "chrome";
        public boolean headless = true;
        public boolean remote = false;
        public String gridUrl = "";
        public Window window = new Window();
    }

    public static class Window {
        public int width = 1440;
        public int height = 900;
    }

    public static class Timeouts {
        public int explicitSeconds = 20;
        public int pageLoadSeconds = 60;
    }

    public static class Artifacts {
        public boolean screenshotOnFailure = true;
        public boolean pageSourceOnFailure = false;
    }

    public static class Reporting {
        public boolean enabled = true;
        public String outputRoot = "build/af-reports";
    }


    public String resolveBaseUrl(String env) {
        if (baseUrl == null || env == null || !baseUrl.containsKey(env)) {
            throw new IllegalStateException("baseUrl mising for env=" + env + " in product config");
        }
        return baseUrl.get(env);
    }
}
