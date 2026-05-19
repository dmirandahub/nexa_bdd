package com.nexa.hooks;

import com.nexa.config.DriverFactory;
import com.nexa.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Hooks {

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        System.out.println("\n===== Starting: " + scenario.getName() + " =====");
        DriverFactory.initDriver();
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                // Capture and embed screenshot on failure
                String path = ScreenshotUtils.capture(scenario.getName());
                if (path != null) {
                    byte[] screenshot = Files.readAllBytes(Paths.get(path));
                    scenario.attach(screenshot, "image/png", "Failure Screenshot");
                    System.out.println("Screenshot saved: " + path);
                }
            }
            System.out.println("Status: " + scenario.getStatus());
        } catch (Exception e) {
            System.err.println("Error in teardown: " + e.getMessage());
        } finally {
            DriverFactory.quitDriver();
        }
    }
}
