package com.candor.shop.core;

import java.net.MalformedURLException;
import java.net.URI;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/** Creates the browser chosen with -Dbrowser, either on this machine or on Selenium Grid. */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        String browser = System.getProperty("browser", "chrome");
        return switch (browser) {
            case "chrome" -> Config.GRID_URL.isEmpty() ? new ChromeDriver(chrome()) : onGrid(chrome());
            case "firefox" -> Config.GRID_URL.isEmpty() ? new FirefoxDriver(firefox()) : onGrid(firefox());
            default -> throw new IllegalArgumentException("Unknown browser: " + browser);
        };
    }

    private static ChromeOptions chrome() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,900", "--lang=en-US");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private static FirefoxOptions firefox() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1366", "--height=900");
        options.addPreference("intl.accept_languages", "en-US");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("-headless");
        }
        return options;
    }

    private static WebDriver onGrid(Capabilities options) {
        try {
            return new RemoteWebDriver(URI.create(Config.GRID_URL).toURL(), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Bad grid.url: " + Config.GRID_URL, e);
        }
    }
}
