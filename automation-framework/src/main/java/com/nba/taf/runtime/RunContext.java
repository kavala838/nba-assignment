package com.nba.taf.runtime;

import com.nba.taf.config.Config;

import java.nio.file.Path;
import java.time.Instant;
import java.util.UUID;

public final class RunContext {
    private final String product;
    private final String env;
    private final String runId;
    private final Path outputDir;
    public final Config cfg;

    public RunContext(String product, String env, String outputRoot, Config cfg) {
        this.product = product;
        this.env = env;
        this.runId = Instant.now().toString().replace(":", "").replace(".", "") + "-" + UUID.randomUUID();

        this.outputDir = Path.of(outputRoot, product, env, runId);
        this.cfg= cfg;
    }

    public String product() { return product; }
    public String env() { return env; }
    public String runId() { return runId; }
    public Path outputDir() { return outputDir; }

    public Path extentHtmlPath() {
        return outputDir.resolve("extent.html");
    }

    public Path artifactsDir() {
        return outputDir.resolve("artifacts");
    }
}
