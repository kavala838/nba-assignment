package com.nba.core.pages.shop;

import com.nba.taf.ui.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Navbar extends BasePage {

    private static final String visibleNavItemPath = "//a[text()='%s']";
    private static final String subNavItem = "//div[@label=\"%s\"]";

    public void selectTheseNav(String navItem, String subItem) throws InterruptedException {
        WebElement nav = findByXpathWithRetry(String.format(visibleNavItemPath, navItem), 10);
        //waits().waitTillInteractable(nav);
        hover(nav);

        hoverAndClick(driver().findElement(By.xpath(String.format(subNavItem, subItem))));
        Thread.sleep(4000);
    }
}
