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

  Scenario: Many wrong passwords from a data file
    Then every password listed in "refused-passwords.csv" is refused

  Scenario: Login still works after a button is renamed (self-healing)
    When the login button has been renamed by a developer
    And the customer logs in on that page
    Then the product list is shown
    And the shop answers on a good day
