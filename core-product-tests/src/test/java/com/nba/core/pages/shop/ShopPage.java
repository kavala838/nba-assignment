package com.nba.core.pages.shop;

import com.nba.taf.ui.BasePage;
import com.nba.taf.ui.PageProvider;

import java.lang.reflect.InvocationTargetException;

public class ShopPage extends BasePage {
    private Navbar navbar;

    public Navbar navbar() throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        if (navbar == null) {
            navbar = PageProvider.get(Navbar.class);
        }
        return navbar;
    }

    public boolean isPageLoaded(){
        //waits().waitTillInteractable(matchCardsSection);
        //return matchCardsSection.isDisplayed();
        return true;
    }

}
