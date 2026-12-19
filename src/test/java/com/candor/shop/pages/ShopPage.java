package com.candor.shop.pages;

import java.util.List;

import com.candor.shop.core.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** The product list and search results. */
public class ShopPage extends BasePage {
    private final By productNames = By.cssSelector("app-product .name");

    public ShopPage(WebDriver driver) {
        super(driver);
    }

    public ShopPage search(String word) {
        driver.get(Config.BASE_URL + "/#/search?q=" + word);
        return this;
    }

    public List<String> waitForResults(String word) {
        String wanted = word.toLowerCase();
        return wait.ignoring(org.openqa.selenium.StaleElementReferenceException.class).until(d -> {
            List<String> names = d.findElements(productNames).stream()
                    .map(WebElement::getText).map(String::trim).filter(n -> !n.isEmpty()).toList();
            boolean loaded = !names.isEmpty() && names.stream().anyMatch(n -> n.toLowerCase().contains(wanted));
            return loaded ? names : null;
        });
    }

    public ShopPage addToBasket(String productName) {
        click(By.xpath("//app-product[.//div[contains(@class,'name') and normalize-space()='" + productName
                + "']]//button[contains(@class,'btn-basket')]"));
        return this;
    }

    public CheckoutPage goToBasket() {
        driver.get(Config.BASE_URL + "/#/basket");
        return new CheckoutPage(driver);
    }
}
