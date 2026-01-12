package com.nba.taf.ui;

import com.nba.taf.driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import static java.lang.Thread.sleep;

public abstract class BasePage {
    protected WebDriver driver() {
        return DriverManager.get();
    }

    protected Waits waits() {
        return new Waits(driver());
    }

    protected com.nba.taf.ui.Actions actions() {
        return new com.nba.taf.ui.Actions(driver(), waits());
    }

    protected void hover(WebElement element) {
        Actions actions = new Actions(driver());
        actions.moveToElement(element).perform();
    }

    protected void hoverAndClick(WebElement element) {
        Actions actions = new Actions(driver());
        actions.moveToElement(element).click().perform();
    }

    protected WebElement findByXpathWithRetry(String xpath, int timeoutSeconds) {
        WebDriver driver = driver();
        long end = System.currentTimeMillis() + timeoutSeconds * 1000L;
        Exception lastError = null;

        while (System.currentTimeMillis() < end) {
            try {
                WebElement el = driver.findElement(By.xpath(xpath));
                if (el.isDisplayed()) {
                    return el;
                }
            } catch (Exception e) {
                lastError = e;
                try {
                    sleep(500);
                } catch (InterruptedException ignored) {}
            }
        }

        throw new RuntimeException(
                "Element not found using XPath within " + timeoutSeconds + " seconds: " + xpath,
                lastError
        );
    }

    protected void switchToNewWindow() {
        WebDriver driver = driver();
        String current = driver.getWindowHandle();

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(current)) {
                driver.switchTo().window(handle);
                return;
            }
        }

        throw new RuntimeException("No new window found to switch to");
    }

    protected void zoomOut(int times) throws InterruptedException {
        Actions actions = new Actions(driver());
        for (int i = 0; i < times; i++) {
            System.out.println("Prinitingggggggggggggg");
            actions.keyDown(Keys.CONTROL)
                    .sendKeys(Keys.SUBTRACT)
                    .keyUp(Keys.CONTROL)
                    .perform();
            sleep(300);
        }
    }

    public void setZoomPercent(int percent) {
        ((JavascriptExecutor) driver()).executeScript(
                "document.body.style.zoom = arguments[0] + '%';", percent
        );
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver())
                .executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);
    }

}
