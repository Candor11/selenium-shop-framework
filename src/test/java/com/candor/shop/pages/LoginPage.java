package com.candor.shop.pages;

import com.candor.shop.core.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By email = By.id("email");
    private final By password = By.id("password");
    private final By loginButton = By.id("loginButton");
    private final By error = By.cssSelector("app-login .error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        // These cookies stop the welcome pop-ups of our local shop from covering the page.
        driver.get(Config.BASE_URL);
        driver.manage().addCookie(new Cookie("welcomebanner_status", "dismiss"));
        driver.manage().addCookie(new Cookie("cookieconsent_status", "dismiss"));
        driver.get(Config.BASE_URL + "/#/login");
        driver.navigate().refresh();
        return this;
    }

    public LoginPage logIn(String user, String pass) {
        type(email, user);
        type(password, pass);
        click(loginButton);
        return this;
    }

    public ShopPage expectSuccess() {
        waitForAddress("/search");
        return new ShopPage(driver);
    }

    public String errorMessage() {
        return visible(error).getText().trim();
    }
}
