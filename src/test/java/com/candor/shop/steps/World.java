package com.candor.shop.steps;

import com.candor.shop.api.ShopApi;
import com.candor.shop.core.DriverFactory;
import com.candor.shop.db.ShopDatabase;
import org.openqa.selenium.WebDriver;

/** What one scenario shares between its steps. Every scenario gets its own copy. */
public class World {
    final ShopApi api = new ShopApi();
    final ShopDatabase database = new ShopDatabase();
    ShopApi.Customer customer;
    String orderId;
    private WebDriver driver;

    WebDriver driver() {
        if (driver == null) {
            driver = DriverFactory.create();
        }
        return driver;
    }

    boolean hasBrowser() {
        return driver != null;
    }
}
