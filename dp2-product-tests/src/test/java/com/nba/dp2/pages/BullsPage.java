package com.nba.dp2.pages;

import com.nba.taf.ui.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class BullsPage extends BasePage {

    @FindBy(xpath = "//footer//div[contains(@class,'flex flex-col px-4')]//a")
    private List<WebElement> footerLinks;

    @FindBy(tagName = "footer")
    private WebElement footer;

    public List<String> getAllFooterLinks(){
        scrollIntoView(footer);
        return footerLinks.stream().map(link->link.getAttribute("href")).toList();
    }



}
