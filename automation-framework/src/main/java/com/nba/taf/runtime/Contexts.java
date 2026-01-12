package com.nba.taf.runtime;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;

public final class Contexts {
    private Contexts() {}

    private static volatile RunContext RUN;

    private static final ThreadLocal<WebDriver> TL_DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<ExtentTest> TL_TEST = new ThreadLocal<>();

    public static RunContext run() {
        if (RUN == null) throw new IllegalStateException("runcontext is not initialized");
        return RUN;
    }

    public static void initRunOnce(RunContext run) {
        if (RUN == null) {
            synchronized (Contexts.class) {
                if (RUN == null) RUN = run;
            }
        }
    }

    public static void setDriver(WebDriver d) { TL_DRIVER.set(d); }

    public static boolean hasDriver() {
        return TL_DRIVER.get() != null;
    }

    public static WebDriver driver() {
        WebDriver d = TL_DRIVER.get();
        if (d == null) throw new IllegalStateException("WebDriver not set for this scenario");
        return d;
    }

    public static void clearDriver() { TL_DRIVER.remove(); }

    public static void setTest(ExtentTest t) { TL_TEST.set(t); }

    public static ExtentTest test() {
        ExtentTest t = TL_TEST.get();
        if (t == null) throw new IllegalStateException("extentTest not set for this scenario");
        return t;
    }

    public static void clearTest() { TL_TEST.remove(); }
}
