package com.candor.shop.steps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import com.candor.shop.core.Config;
import com.candor.shop.pages.LoginPage;
import com.candor.shop.pages.ShopPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Turns each plain-English line in the .feature files into actions. */
public class ShopSteps {
    private final World world;
    private LoginPage loginPage;
    private ShopPage shop;
    private List<String> results;

    public ShopSteps(World world) {
        this.world = world;
    }

    @Given("a registered customer")
    public void aRegisteredCustomer() {
        world.customer = world.api.newCustomer();
    }

    @Given("the customer has a delivery address and a test card")
    public void addressAndCard() {
        world.api.addAddress(world.customer);
        world.api.addTestCard(world.customer);
    }

    @Given("the customer is logged in")
    public void loggedIn() {
        logInWithRightPassword();
        shop = loginPage.expectSuccess();
    }

    @When("the customer logs in with the right password")
    public void logInWithRightPassword() {
        logInWith(Config.PASSWORD);
    }

    @When("the customer logs in with the password {string}")
    public void logInWith(String password) {
        loginPage = new LoginPage(world.driver()).open().logIn(world.customer.email(), password);
    }

    @Then("the product list is shown")
    public void productListIsShown() {
        shop = loginPage.expectSuccess();
    }

    @Then("the message {string} is shown")
    public void messageIsShown(String message) {
        assertEquals(loginPage.errorMessage(), message);
    }

    @Then("the customer is stored once in the database")
    public void storedOnce() {
        assertEquals(world.database.usersWithEmail(world.customer.email()), 1);
    }

    @When("the customer searches for {string}")
    public void searchFor(String word) {
        results = shop.search(word).waitForResults(word);
    }

    @Then("at least one result includes {string}")
    public void resultsInclude(String word) {
        assertTrue(results.stream().anyMatch(n -> n.toLowerCase().contains(word)), "Results: " + results);
    }

    @When("the customer adds {string} to the basket")
    public void addToBasket(String product) {
        String word = product.split(" ")[0].toLowerCase();
        shop.search(word).waitForResults(word);
        shop.addToBasket(product);
        new WebDriverWait(world.driver(), Duration.ofSeconds(10))
                .until(d -> world.api.basket(world.customer).jsonPath().getList("data.Products").size() == 1);
    }

    @Then("the database shows {int} item(s) in the basket")
    public void databaseShows(int count) {
        assertEquals(world.database.itemsInBasket(world.customer.basketId()), count);
    }

    @When("the customer checks out")
    public void checkOut() {
        world.orderId = shop.goToBasket().placeOrder();
    }

    @Then("the order contains {string} according to the API")
    public void orderContains(String product) {
        assertTrue(world.api.productsInOrder(world.orderId).contains(product));
    }
}
