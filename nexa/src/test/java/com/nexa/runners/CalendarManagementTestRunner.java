package com.nexa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features  = "src/test/resources/features/calendar-management.feature",
        glue      = {"com.nexa.stepsdefs", "com.nexa.hooks"},
        plugin    = {
                "pretty",
                "html:test-output/cucumber-report.html",
                "json:test-output/cucumber-report.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        publish    = false
)
public class CalendarManagementTestRunner extends AbstractTestNGCucumberTests {
}
