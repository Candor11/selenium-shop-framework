package com.candor.shop.tests;

import java.io.ByteArrayInputStream;

import com.candor.shop.api.ShopApi;
import com.candor.shop.db.ShopDatabase;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/** Opens a fresh browser for each screen test and attaches a screenshot on failure. */
public abstract class UiTest {
    protected final ShopApi api = new ShopApi();
    protected final ShopDatabase database = new ShopDatabase();
    protected WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,900", "--lang=en-US");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        if (driver == null) {
            return;
        }
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                byte[] image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Screenshot", "image/png", new ByteArrayInputStream(image), ".png");
                Allure.addAttachment("Page address", driver.getCurrentUrl());
            }
        } finally {
            driver.quit();
        }
    }
}
