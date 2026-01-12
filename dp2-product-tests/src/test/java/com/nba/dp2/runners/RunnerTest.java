package com.nba.dp2.runners;

import com.nba.taf.cucumber.TestNgRunner;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "classpath:features",
        glue = {
                "com.nba.dp2.steps",
                "com.nba.taf.cucumber"
        },
        plugin = {
                "pretty"
        }
)
public class RunnerTest extends TestNgRunner {
}
