package com.nba.core.steps;

import com.nba.core.pages.NewsPage;
import com.nba.core.pages.WarriorsPage;
import com.nba.taf.ui.PageProvider;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class WarriorsPages {
    private final Map<Class<?>, Object> cache = new ConcurrentHashMap<>();

    @SuppressWarnings("unchecked")
    public <T> T get(Class<T> pageClass){
        return (T) cache.computeIfAbsent(pageClass, PageProvider::get);
    }


    public WarriorsPage warriorsPage() {
        return get(WarriorsPage.class);
    }
    public NewsPage newsPage() {
        return get(NewsPage.class);
    }
}
