package com.nba.core.steps;

import com.nba.core.pages.shop.ShopPage;
import com.nba.taf.ui.PageProvider;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ShopPages {
    private final Map<Class<?>, Object> cache = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <T> T get(Class<T> pageClass){
        return (T) cache.computeIfAbsent(pageClass, PageProvider::get);
    }


    public ShopPage shopPage() {
        return get(ShopPage.class);
    }
}
