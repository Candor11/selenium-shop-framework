Feature: Checkout
  A purchase must look right on screen, in the API and in the database.

  Scenario: Buy a product
    Given a registered customer
    And the customer has a delivery address and a test card
    And the customer is logged in
    When the customer adds "Apple Juice (1000ml)" to the basket
    Then the database shows 1 item in the basket
    When the customer checks out
    Then the order contains "Apple Juice (1000ml)" according to the API
    And the database shows 0 items in the basket
