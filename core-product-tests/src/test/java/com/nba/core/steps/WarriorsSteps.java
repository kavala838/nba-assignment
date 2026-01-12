package com.nba.core.steps;

import com.nba.taf.cucumber.Hooks;
import com.nba.taf.driver.DriverManager;
import com.nba.taf.util.Urls;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import java.util.List;

import static org.testng.Assert.assertTrue;

public class WarriorsSteps {

    private final WarriorsPages pages = new WarriorsPages();
    @Given("I open the warriors page")
    public void openWarriors()  {
        DriverManager.get().get(Urls.base());

    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain(String expected)  {
        assertTrue(DriverManager.get().getTitle().contains(expected));
        assertTrue(pages.warriorsPage().isPageLoaded());
    }

    @And("Select {string} nav option and select {string} sub item")
    public void selectNavOption(String navItem, String subItem) {
        pages.warriorsPage().secondaryNavbar().selectTheseNav(navItem, subItem);
    }

    @And("Verify if news loaded")
    public void isNewsLoaded() {
        assertTrue(pages.newsPage().isPageLoaded());
    }

    @And("Get all video count greater than {int}")
    public void getAllVideo(int days) {
        List<String> daysData= pages.newsPage().getVideoCardsData();
        int result = (int) daysData.stream().filter(daysAgo->Integer.valueOf(daysAgo)>=days).count();
        Hooks.scenario().attach(String.valueOf(result), "text/plain", "Video count geater than "+ days+" days ago");
        Hooks.scenario().log("Video count greater than "+ days+" days ago: " + result);
    }
}
