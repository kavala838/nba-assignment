package com.nba.taf.driver;

import com.nba.taf.config.Config;
import com.nba.taf.runtime.Contexts;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public final class DriverManager {
    private DriverManager() {}

    public static void start(Config cfg) {
        WebDriver driver = DriverFactory.create(cfg);
        Contexts.setDriver(driver);
        driver.manage().window().fullscreen();
        driver.manage().window().maximize();
    }

    public static boolean isPresent() {
        return Contexts.hasDriver();
    }

    public static WebDriver get() {
        return Contexts.driver();
    }

    public void zoom(){

    }

    public static void stop() {
        WebDriver d = null;
        try {
            if (Contexts.hasDriver()) {
                d = Contexts.driver();
            }
        } catch (Exception ignored) {
        }

        try {
            if (d != null) d.quit();
        } finally {
            Contexts.clearDriver();
        }
    }
}
