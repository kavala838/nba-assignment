package com.nba.taf.cucumber;

import com.nba.taf.config.Config;
import com.nba.taf.config.ConfigLoader;
import com.nba.taf.driver.DriverManager;
import com.nba.taf.runtime.Contexts;
import com.nba.taf.runtime.RunContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private Config cfg;
    private static final ThreadLocal<Scenario> TL_SCENARIO = new ThreadLocal<>();

    @Before(order = 0)
    public void before(Scenario scenario) {
        TL_SCENARIO.set(scenario);

        String product = System.getProperty("product", "unknown");
        String env = System.getProperty("env", "qa");
        String productConfig = System.getProperty("productConfig", "core-product.yaml");

        cfg = ConfigLoader.load(productConfig);

        Contexts.initRunOnce(new RunContext(product, env, "build/reports", cfg));

        DriverManager.start(cfg);

        scenario.log("start: " + scenario.getName());
        scenario.log("browser=" + cfg.execution.browser + ", headless=" + cfg.execution.headless);
    }

    @After(order = 0)
    public void after(Scenario scenario) {
        try {
            WebDriver driver = DriverManager.get();

            if (scenario.isFailed()) {
                scenario.log("FAILED: " + scenario.getName());

                if (cfg != null && cfg.artifacts.screenshotOnFailure) {
                    byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                    scenario.attach(png, "image/png", "failure-screenshot");
                }
            } else {
                scenario.log("PASSED: " + scenario.getName());
            }
        } catch (Exception e) {
            scenario.log("after hook error: " + e.getMessage());
        } finally {
            DriverManager.stop();
            TL_SCENARIO.remove();
        }
    }

    public static Scenario scenario() {
        return TL_SCENARIO.get();
    }
}
