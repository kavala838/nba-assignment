package com.nba.core.pages;

import com.nba.taf.ui.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SecondaryNavbar extends BasePage {
 private static final String visibleNavItemPath = "//span[text()='%s']";
 private static final String subNavItem = "//a[@title=\"%s\"]";

 public void selectTheseNav(String navItem, String subItem) {
     WebElement nav = findByXpathWithRetry(String.format(visibleNavItemPath, navItem), 10);
     hover(nav);
     hoverAndClick(driver().findElement(By.xpath(String.format(subNavItem, subItem))));
 }
}
