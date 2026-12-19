package com.candor.shop.core;

/** Settings. Each can be changed on the command line, for example -Dbase.url=... */
public final class Config {
    public static final String BASE_URL = System.getProperty("base.url", "http://localhost:3000");
    /** Name of the Docker container running the shop, used to read its database. */
    public static final String CONTAINER = System.getProperty("shop.container", "shop");
    /** Password for the throwaway users the tests create in their own local shop. */
    public static final String PASSWORD = "Test-Only-Pass1!";

    private Config() {
    }
}
