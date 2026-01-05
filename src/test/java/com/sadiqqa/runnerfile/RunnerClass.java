package com.sadiqqa.runnerfile;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:com/sadiqqa/featurefiles",
        glue = "com.sadiqqa.stepdefinition",
        plugin = {"pretty", "html:target/cucumber-report.html",
        						  "json:target/cucumber-report.json",
				  "junit:target/cucumber-report.xml"},
        monochrome = false,dryRun = false,stepNotifications = true,tags = "@Regression"
)
public class RunnerClass {
}
