# Selenium Shop Automation Framework

[![Tests](https://github.com/Candor11/selenium-shop-framework/actions/workflows/tests.yml/badge.svg)](https://github.com/Candor11/selenium-shop-framework/actions/workflows/tests.yml)
**[Latest test report](https://candor11.github.io/selenium-shop-framework/)**

End-to-end tests for an online shop. A purchase made on screen is double-checked through the API and in the database.

**Stack:** Java 17, Selenium 4 and Grid, Cucumber, TestNG, REST Assured, SQLite (JDBC), Allure, Docker, GitHub Actions.

Tests are written in plain English ([features](src/test/resources/features)), run on Chrome and Firefox, several at a time.

- [Test plan](TEST_PLAN.md)

## Features
- **Selenium Grid:** on GitHub, browsers run in separate Grid containers.
- **Data from files:** refused passwords are read from a CSV file.
- **Self-healing locators:** if the main locator breaks, a backup is used and reported. Simple fallbacks, not AI.
- **Unstable test tracker:** a failed scenario runs once more; if it then passes, it is listed as flaky.

## Design
    features -> steps -> pages (screen) -> Chrome or Firefox -> shop in Docker
                     -> api (REST) -> shop
                     -> db (SQL)   -> shop database

## Run
Needs Java 17+, Maven, Chrome and Docker.

    docker run -d --name shop -p 3000:3000 bkimminich/juice-shop:v20.5.0
    mvn test                     # Chrome
    mvn test -Dbrowser=firefox   # Firefox
