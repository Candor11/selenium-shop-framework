Feature: Login
  Customers need to log in safely.

  Background:
    Given a registered customer

  Scenario: Valid password
    When the customer logs in with the right password
    Then the product list is shown
    And the customer is stored once in the database

  Scenario Outline: Refused login
    When the customer logs in with the password "<password>"
    Then the message "Invalid email or password." is shown

    Examples:
      | password          |
      | wrong-password    |
      | test-only-pass1!  |
      | ' OR 1=1 --       |
