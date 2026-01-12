package com.nba.taf.ui;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Actions {
    private final WebDriver driver;
    private final Waits waits;

    public Actions(WebDriver driver, Waits waits) {
        this.driver = driver;
        this.waits = waits;
    }

    public void open(String url) {
        driver.get(url);
    }

    public void click(WebElement el) {
        waits.waitTillInteractable(el).click();
    }

    public void type(WebElement el, String text) {
        WebElement e = waits.waitTillInteractable(el);
        e.clear();
        e.sendKeys(text);
    }

    public String text(WebElement el) {
        return waits.waitTillVisible(el).getText();
    }
}
