package com.candor.shop.core;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

import io.qameta.allure.Allure;

/** Records every time a backup locator had to be used, so someone can fix the main one. */
public final class Healing {
    public static final Path LOG = Path.of("target", "healed-locators.txt");

    private Healing() {
    }

    public static synchronized void record(String element, String backup) {
        String line = element + ": main locator failed, used backup " + backup;
        Allure.step(line);
        try {
            Files.createDirectories(LOG.getParent());
            Files.writeString(LOG, line + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Could not write healing log: " + e.getMessage());
        }
    }
}
