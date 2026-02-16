Feature: Create BUY transaction

  @buy
  Scenario: Create BUY transaction
    Given user is on Quick Trade screen
    When user enters quantity and price
    And user clicks Buy
    Then transaction response should be shown