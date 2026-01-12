package com.nba.taf.ui;

import com.nba.taf.driver.DriverManager;
import org.openqa.selenium.support.PageFactory;

//All pom pages in all product-tests are initialized here

public final class PageProvider {
    public static <T> T get(Class<T> pageClass) {
        try {
            T page = pageClass.getDeclaredConstructor().newInstance();
            PageFactory.initElements(DriverManager.get(), page);
            return page;
        } catch (Exception e) {
            throw new RuntimeException("Failed to create page: " + pageClass.getName(), e);
        }
    }
}
