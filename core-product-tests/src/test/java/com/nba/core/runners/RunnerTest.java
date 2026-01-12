package com.nba.core.runners;

import com.nba.taf.cucumber.TestNgRunner;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features",
        glue = {
                "com.nba.core.steps",
                "com.nba.taf.cucumber"
        },
        plugin = {
                "pretty"
        }
)
public class RunnerTest extends TestNgRunner {
}
