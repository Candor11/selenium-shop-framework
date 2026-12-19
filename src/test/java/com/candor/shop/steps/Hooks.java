package com.candor.shop.steps;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/** Runs after each scenario: keeps a screenshot if it failed, then closes the browser. */
public class Hooks {
    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @After
    public void closeBrowser(Scenario scenario) {
        if (!world.hasBrowser()) {
            return;
        }
        try {
            if (scenario.isFailed()) {
                byte[] image = ((TakesScreenshot) world.driver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(image, "image/png", "Screenshot");
                scenario.attach(world.driver().getCurrentUrl(), "text/plain", "Page address");
            }
        } finally {
            world.driver().quit();
        }
    }
}
