package com.candor.shop.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.candor.shop.api.ShopApi.Customer;
import com.candor.shop.core.Config;
import com.candor.shop.pages.LoginPage;
import com.candor.shop.pages.ShopPage;
import org.testng.annotations.Test;

public class CheckoutTest extends UiTest {
    private static final String PRODUCT = "Apple Juice (1000ml)";

    @Test(description = "Buy a product on screen, then confirm it through the API and the database")
    public void orderIsPlacedAndRecorded() {
        // Prepare data through the API: faster and steadier than clicking through forms.
        Customer customer = api.newCustomer();
        api.addAddress(customer);
        api.addTestCard(customer);

        ShopPage shop = new LoginPage(driver).open()
                .logIn(customer.email(), Config.PASSWORD).expectSuccess()
                .search("apple");
        shop.waitForResults("apple");
        shop.addToBasket(PRODUCT);

        waitUntilBasketHas(customer, 1);
        assertEquals(database.itemsInBasket(customer.basketId()), 1, "Database: item in basket");

        String orderId = shop.goToBasket().placeOrder();

        assertTrue(api.productsInOrder(orderId).contains(PRODUCT), "API: product in order");
        assertEquals(database.itemsInBasket(customer.basketId()), 0, "Database: basket emptied");
    }

    private void waitUntilBasketHas(Customer customer, int count) {
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(d -> api.basket(customer).jsonPath().getList("data.Products").size() == count);
    }
}
