package com.candor.shop.core;

/** Settings. Each can be changed on the command line, for example -Dbase.url=... */
public final class Config {
    /** The shop address as the browser sees it. */
    public static final String BASE_URL = System.getProperty("base.url", "http://localhost:3000");
    /** The shop address as the API tests see it. Differs when the browser runs in a Grid container. */
    public static final String API_URL = System.getProperty("api.url", BASE_URL);
    /** Set to use Selenium Grid, for example http://localhost:4444. Empty means a browser on this machine. */
    public static final String GRID_URL = System.getProperty("grid.url", "");
    /** Name of the Docker container running the shop, used to read its database. */
    public static final String CONTAINER = System.getProperty("shop.container", "shop");
    /** Password for the throwaway users the tests create in their own local shop. */
    public static final String PASSWORD = "Test-Only-Pass1!";

    private Config() {
    }
}
