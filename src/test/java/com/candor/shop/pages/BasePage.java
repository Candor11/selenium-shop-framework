package com.candor.shop.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Common actions shared by every page. */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void type(By locator, String value) {
        visible(locator).sendKeys(value);
    }

    /** Retries while a pop-up message covers the button or the page is redrawing. */
    protected void click(By locator) {
        wait.ignoring(ElementClickInterceptedException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    WebElement element = d.findElement(locator);
                    if (!element.isDisplayed() || !element.isEnabled()) {
                        return false;
                    }
                    element.click();
                    return true;
                });
    }

    /**
     * Self-healing click: tries the main locator first, then each backup.
     * A backup that works is recorded so the main locator can be repaired.
     */
    protected void healingClick(String element, By main, By... backups) {
        By found = wait.until(d -> {
            if (!d.findElements(main).isEmpty()) {
                return main;
            }
            for (By backup : backups) {
                if (!d.findElements(backup).isEmpty()) {
                    return backup;
                }
            }
            return null;
        });
        if (!found.equals(main)) {
            com.candor.shop.core.Healing.record(element, found.toString());
        }
        click(found);
    }

    protected void waitForAddress(String part) {
        wait.until(ExpectedConditions.urlContains(part));
    }
}
