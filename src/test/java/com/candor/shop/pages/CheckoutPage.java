package com.candor.shop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Basket, address, delivery, payment and order summary, in that order. */
public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    /** Goes through every checkout step and returns the new order number. */
    public String placeOrder() {
        click(By.id("checkoutButton"));
        waitForAddress("/address/select");
        click(By.cssSelector("app-address mat-radio-button"));
        click(By.cssSelector("app-address button.btn-next"));

        waitForAddress("/delivery-method");
        click(By.cssSelector("app-delivery-method mat-radio-button"));
        click(By.cssSelector("app-delivery-method button.nextButton"));

        waitForAddress("/payment/shop");
        click(By.cssSelector("app-payment-method mat-radio-button"));
        click(By.cssSelector("app-payment button.nextButton"));

        waitForAddress("/order-summary");
        click(By.id("checkoutButton"));

        waitForAddress("/order-completion/");
        String url = driver.getCurrentUrl();
        return url.substring(url.lastIndexOf('/') + 1);
    }
}
