Feature: Shopping Cart
  Verify the behaviour of the shopping cart.

  Background:
    Given an empty shopping cart

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 "Pen"
   Then the cart should contain 1 "Pen"

  @regression
  Scenario: Add the same item twice
    When the customer adds 1 "Pen"
    And the customer adds 2 "Pen"
    Then the cart should contain 3 "Pen"

  @regression
  Scenario: Remove an item from the cart
    When the customer adds 1 "Notebook"
    And the customer removes "Notebook"
    Then the cart should contain 0 "Notebook"
    But the cart should not contain "Notebook"

  @smoke
  Scenario: Empty cart total
    Then the cart total should be 0.0

  @regression
  Scenario: Calculate subtotal of mixed items
    When the customer adds 2 "Pen"
    And the customer adds 3 "Notebook"
    Then the cart subtotal should be $19.0

  @regression
  Scenario: Shipping charged below 50 dollars
    When the customer adds 1 "Backpack"
    Then the shipping charge should be $5.0

  @regression
  Scenario: Free shipping on eligible orders
    When the customer adds 1 "Headphones"
    Then the shipping charge should be $0.0

  @negative
  Scenario: Reject zero quantity
    When the customer adds 0 "Pen"
    Then the error message should be "Quantity must be at least 1"

  @negative
  Scenario: Reject an eleventh unit
    When the customer adds 10 "Pen"
    And the customer adds 1 "Pen"
    Then the error message should be "Maximum quantity is 10"

  @negative
  Scenario: Removed item must not exist
    When the customer adds 1 "Notebook"
    And the customer removes "Notebook"
    Then the cart should not contain "Notebook"

  @regression
  Scenario Outline: Verify discounts and shipping
    When the customer prepares a cart with subtotal <subtotal>
    And the customer applies discount "<code>"
    Then the discount result should be "<result>"
    And the discounted subtotal should be <discounted>
    And the shipping charge should be $<shipping>

    Examples:
      | subtotal | code    | result       | discounted | shipping |
      | 40       | SAVE10  | Success      | 36.0       | 5.0      |
      | 99       | SAVE20  | Success      | 99.0       | 0.0      |
      | 100      | SAVE20  | Success      | 80.0       | 0.0      |
      | 40       | INVALID | Invalid code | 40.0       | 5.0      |
      | 49       |         | Success      | 49.0       | 5.0      |
      | 50       |         | Success      | 50.0       | 0.0      |

  @regression
  Scenario: Add multiple items using a data table
    When the customer adds these items
      | item     | quantity |
      | Pen      | 2        |
      | Notebook | 3        |
      | Backpack | 1        |
    Then the cart subtotal should be $59.0
    And the cart should contain 2 "Pen"
    And the shipping charge should be $0.0

      @negative
  Scenario: Verify expected error and unchanged cart
    When the customer adds 0 "Pen"
    Then the error message should be "Quantity must be at least 1"
    And the cart should contain 0 "Pen"

  @regression
  Scenario: Verify fresh scenario state
    Then no error should occur
    And the cart total should be 0.0
    When the customer adds 2 "Pen"
    Then no error should occur
    And the cart should contain 2 "Pen"