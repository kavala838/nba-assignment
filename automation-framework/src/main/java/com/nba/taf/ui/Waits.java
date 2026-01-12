package com.nba.taf.ui;

import com.nba.taf.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Waits {
    private final WebDriverWait wait;

    public Waits(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public WebElement clickable(By by) {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    public void open(String url) {
        DriverManager.get().get(url);
    }

    public WebElement waitTillVisible(WebElement el) {
        return wait.until(ExpectedConditions.visibilityOf(el));
    }


    public WebElement waitTillInteractable(WebElement el) {
        wait.until(ExpectedConditions.visibilityOf(el));
        wait.until(ExpectedConditions.elementToBeClickable(el));

        wait.until(notOverlapped(el));
        return el;
    }

    private ExpectedCondition<Boolean> notOverlapped(WebElement el) {
        return driver -> {
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                Boolean result = (Boolean) js.executeScript(
                        """
                        const el = arguments[0];
                        const rect = el.getBoundingClientRect();
                        const cx = rect.left + rect.width / 2;
                        const cy = rect.top + rect.height / 2;
                        const topEl = document.elementFromPoint(cx, cy);
                        return topEl === el || el.contains(topEl);
                        """,
                        el
                );
                return Boolean.TRUE.equals(result);
            } catch (Exception e) {
                return false;
            }
        };
    }
}
