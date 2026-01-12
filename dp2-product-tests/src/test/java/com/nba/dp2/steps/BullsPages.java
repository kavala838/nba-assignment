package com.nba.dp2.steps;

import com.nba.dp2.pages.BullsPage;
import com.nba.taf.ui.PageProvider;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BullsPages {
    private final Map<Class<?>, Object> cache = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <T> T get(Class<T> pageClass){
        return (T) cache.computeIfAbsent(pageClass, PageProvider::get);
    }


    public BullsPage bullsPage() {
        return get(BullsPage.class);
    }
}
