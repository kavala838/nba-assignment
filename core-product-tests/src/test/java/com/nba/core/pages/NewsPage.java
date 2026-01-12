package com.nba.core.pages;

import com.nba.taf.ui.PageProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class NewsPage {

    @FindBy(xpath = "//h3[text()='NEWS']")
    private WebElement newsHeader;

    @FindBy(xpath = "//h3[text()='VIDEOS']/ancestor::div[2]//ul[@data-testid='content-grid-']//li//div[@data-testid='tile-article']")
    private List<WebElement> videoCards;

    private static final By daysXpath = By.xpath(".//div[@data-testid='tile-meta']//span");

    private SecondaryNavbar secondaryNavbar;

    public SecondaryNavbar secondaryNavbar(){
        if (secondaryNavbar == null) {
            secondaryNavbar = PageProvider.get(SecondaryNavbar.class);
        }
        return secondaryNavbar;
    }

    public boolean isPageLoaded(){
        return newsHeader.isDisplayed();
    }

    public List<String> getVideoCardsData(){
       return videoCards.stream().map(card->card
                .findElement(daysXpath)
                .getText()
                .replace('d',' ').trim()).toList();
    }
}
