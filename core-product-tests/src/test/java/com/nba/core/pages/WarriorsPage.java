package com.nba.core.pages;

import com.nba.taf.ui.BasePage;
import com.nba.taf.ui.PageProvider;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WarriorsPage extends BasePage {

    @FindBy(xpath = "//div[@class='swiper swiper-initialized swiper-horizontal swiper-pointer-events']")
    private WebElement matchCardsSection;

    @FindBy(xpath = "//div[@class='p-2 absolute right-3 hover:cursor-pointer']")
    private WebElement closeMark;
    private SecondaryNavbar secondaryNavbar;

    public SecondaryNavbar secondaryNavbar(){
        if (secondaryNavbar == null) {
            secondaryNavbar = PageProvider.get(SecondaryNavbar.class);
        }
        return secondaryNavbar;
    }


    public boolean isPageLoaded()  {
        waits().waitTillInteractable(closeMark);
        closeMark.click();setZoomPercent(90);
        return true;
    }
}
