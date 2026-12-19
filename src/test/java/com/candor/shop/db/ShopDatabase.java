package com.candor.shop.db;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.candor.shop.core.Config;

/** Reads the shop's database with SQL. It copies the file out of the container first. */
public class ShopDatabase {

    public int itemsInBasket(int basketId) {
        return count("SELECT COUNT(*) FROM BasketItems WHERE BasketId = ?", basketId);
    }

    public int usersWithEmail(String email) {
        return count("SELECT COUNT(*) FROM Users WHERE email = ?", email);
    }

    private int count(String sql, Object value) {
        try (Connection db = DriverManager.getConnection("jdbc:sqlite:" + copyOfDatabase());
             PreparedStatement query = db.prepareStatement(sql)) {
            query.setObject(1, value);
            try (ResultSet rows = query.executeQuery()) {
                rows.next();
                return rows.getInt(1);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database query failed", e);
        }
    }

    private Path copyOfDatabase() {
        try {
            Path folder = Files.createDirectories(Path.of("target", "db"));
            Path file = Files.createTempFile(folder, "shop-", ".sqlite");
            Files.deleteIfExists(file);
            Process copy = new ProcessBuilder("docker", "cp",
                    Config.CONTAINER + ":/juice-shop/data/juiceshop.sqlite", file.toString())
                    .inheritIO().start();
            if (copy.waitFor() != 0) {
                throw new IllegalStateException("Could not copy the database. Is the shop container running?");
            }
            return file;
        } catch (IOException e) {
            throw new IllegalStateException("Could not copy the database", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while copying the database", e);
        }
    }
}
