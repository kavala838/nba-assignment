package com.nba.taf.driver;

import com.nba.taf.config.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public final class DriverFactory {
    private DriverFactory() {}

    public static WebDriver create(Config cfg) {
        try {
            if (cfg.execution.remote) {
                // if in remote mode, browser is on on grid node.
                return new RemoteWebDriver(new URL(cfg.execution.gridUrl), RemoteCaps.build(cfg));
            }

            String browser = (cfg.execution.browser == null ? "chrome" : cfg.execution.browser).toLowerCase();

            if (browser.equals("firefox")) {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                if (cfg.execution.headless) options.addArguments("-headless");
                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);

                WebDriver d = new FirefoxDriver(options);
                d.manage().window().setSize(new Dimension(cfg.execution.window.width, cfg.execution.window.height));
                return d;
            }

            if (browser.equals("edge")) {
                WebDriverManager.edgedriver().setup();
                EdgeOptions options = new EdgeOptions();
                if (cfg.execution.headless) options.addArguments("--headless=new");
                options.addArguments("--window-size=" + cfg.execution.window.width + "," + cfg.execution.window.height);
                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                return new EdgeDriver(options);
            }

            // default chrome
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if (cfg.execution.headless) options.addArguments("--headless=new");
            options.addArguments("--window-size=" + cfg.execution.window.width + "," + cfg.execution.window.height);
            options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
            return new ChromeDriver(options);

        } catch (Exception e) {
            throw new RuntimeException("Failed to create WebDriver", e);
        }
    }

    static final class RemoteCaps {
        static org.openqa.selenium.Capabilities build(Config cfg) {
            String browser = (cfg.execution.browser == null ? "chrome" : cfg.execution.browser).toLowerCase();

            if (browser.equals("firefox")) {
                FirefoxOptions o = new FirefoxOptions();
                if (cfg.execution.headless) o.addArguments("-headless");
                return o;
            }

            if (browser.equals("edge")) {
                EdgeOptions o = new EdgeOptions();
                if (cfg.execution.headless) o.addArguments("--headless=new");
                o.addArguments("--window-size=" + cfg.execution.window.width + "," + cfg.execution.window.height);
                return o;
            }

            ChromeOptions o = new ChromeOptions();
            if (cfg.execution.headless) o.addArguments("--headless=new");
            o.addArguments("--window-size=" + cfg.execution.window.width + "," + cfg.execution.window.height);
            return o;
        }
    }
}
