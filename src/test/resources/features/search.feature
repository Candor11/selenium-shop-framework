Feature: Product search

  Scenario Outline: Search for a product
    Given a registered customer
    And the customer is logged in
    When the customer searches for "<word>"
    Then at least one result includes "<word>"

    Examples:
      | word   |
      | apple  |
      | banana |
      | lemon  |
