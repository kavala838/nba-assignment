package com.nba.core.steps;

import com.nba.taf.driver.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

import java.lang.reflect.InvocationTargetException;


public class ShopSteps {
    private final ShopPages pages = new ShopPages();
    @Given("I open the home page")
    public void i_open_the_home_page() {
        DriverManager.get().get("https://example.com");
    }

    @And("Select {string} nav option and select {string} sub item in shop")
    public void selectNavOption(String navItem, String subItem) throws InterruptedException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        pages.shopPage().navbar().selectTheseNav(navItem, subItem);
    }
}
