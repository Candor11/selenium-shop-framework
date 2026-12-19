package com.candor.shop.tests;

import static org.testng.Assert.assertEquals;

import com.candor.shop.api.ShopApi.Customer;
import com.candor.shop.core.Config;
import com.candor.shop.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends UiTest {

    @Test(description = "A registered customer can log in")
    public void customerCanLogIn() {
        Customer customer = api.newCustomer();

        new LoginPage(driver).open().logIn(customer.email(), Config.PASSWORD).expectSuccess();

        assertEquals(database.usersWithEmail(customer.email()), 1, "User should be stored once");
    }

    @Test(description = "A wrong password shows an error")
    public void wrongPasswordShowsError() {
        Customer customer = api.newCustomer();

        String message = new LoginPage(driver).open().logIn(customer.email(), "wrong-password").errorMessage();

        assertEquals(message, "Invalid email or password.");
    }
}
