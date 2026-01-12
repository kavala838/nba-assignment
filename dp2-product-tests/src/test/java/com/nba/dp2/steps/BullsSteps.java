package com.nba.dp2.steps;

import com.nba.dp2.util.CsvUtil;
import com.nba.taf.cucumber.Hooks;
import com.nba.taf.driver.DriverManager;
import com.nba.taf.util.Urls;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import java.util.HashSet;
import java.util.List;

import static org.testng.Assert.assertTrue;

public class BullsSteps {

    private final BullsPages pages = new BullsPages();
    @Given("I open the bulls page")
    public void openWarriors()  {
        DriverManager.get().get(Urls.base());

    }

    @Then("the page title should contain {string}")
    public void the_page_title_should_contain(String expected) throws InterruptedException {
        assertTrue(DriverManager.get().getTitle().contains(expected));
    }

    @Then("List all footer links")
    public void getFooterLinks()  {
        List<String> links=pages.bullsPage().getAllFooterLinks();
        assertTrue(new HashSet<>(links).size()==links.size());
        var file = CsvUtil.writeCsv("videos", links);
        Hooks.scenario().log("Output csv file with footer links created at: " + file.toAbsolutePath());
    }

}
