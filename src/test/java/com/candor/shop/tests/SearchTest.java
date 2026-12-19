package com.candor.shop.tests;

import static org.testng.Assert.assertTrue;

import java.util.List;

import com.candor.shop.api.ShopApi.Customer;
import com.candor.shop.core.Config;
import com.candor.shop.pages.LoginPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SearchTest extends UiTest {

    @DataProvider
    public Object[][] searchWords() {
        return new Object[][] {{"apple"}, {"banana"}, {"lemon"}};
    }

    @Test(dataProvider = "searchWords", description = "Search shows matching products")
    public void searchFindsProducts(String word) {
        Customer customer = api.newCustomer();

        List<String> names = new LoginPage(driver).open()
                .logIn(customer.email(), Config.PASSWORD).expectSuccess()
                .search(word).waitForResults(word);

        assertTrue(names.stream().anyMatch(n -> n.toLowerCase().contains(word)), "Results: " + names);
    }
}
