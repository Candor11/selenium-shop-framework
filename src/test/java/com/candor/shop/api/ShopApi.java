package com.candor.shop.api;

import static io.restassured.RestAssured.given;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.candor.shop.core.Config;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/** The shop's API calls in one place. Used to prepare data and to double-check results. */
public class ShopApi {

    /** A fresh customer. Every test makes its own, so tests never disturb each other. */
    public record Customer(String email, String token, int basketId) {
    }

    private RequestSpecification request() {
        return given().baseUri(Config.BASE_URL).contentType(ContentType.JSON).filter(new AllureRestAssured());
    }

    private RequestSpecification as(Customer customer) {
        return request().header("Authorization", "Bearer " + customer.token());
    }

    public Customer newCustomer() {
        String email = "qa-" + UUID.randomUUID() + "@example.test";
        request().body(Map.of("email", email, "password", Config.PASSWORD, "passwordRepeat", Config.PASSWORD))
                .post("/api/Users").then().statusCode(201);
        Response login = login(email, Config.PASSWORD);
        login.then().statusCode(200);
        return new Customer(email, login.path("authentication.token"), login.path("authentication.bid"));
    }

    public Response login(String email, String password) {
        return request().body(Map.of("email", email, "password", password)).post("/rest/user/login");
    }

    public void addAddress(Customer customer) {
        as(customer).body(Map.of("fullName", "Test Buyer", "mobileNum", 9999999999L, "zipCode", "100001",
                "streetAddress", "12 Test Street", "city", "Testville", "state", "TS", "country", "India"))
                .post("/api/Addresss").then().statusCode(201);
    }

    public void addTestCard(Customer customer) {
        // 4111 1111 1111 1111 is a well known dummy card number used only for testing.
        as(customer).body(Map.of("fullName", "Test Buyer", "cardNum", 4111111111111111L,
                "expMonth", 12, "expYear", 2090))
                .post("/api/Cards").then().statusCode(201);
    }

    public Response basket(Customer customer) {
        return as(customer).get("/rest/basket/{id}", customer.basketId());
    }

    public List<String> productsInOrder(String orderId) {
        return request().get("/rest/track-order/{id}", orderId)
                .then().statusCode(200).extract().path("data[0].products.name");
    }
}
