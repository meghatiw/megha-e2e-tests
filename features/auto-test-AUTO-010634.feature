## Feature: Create SELL transaction for Megha Bank

In order to sell my holdings as a bank user, I want to create a SELL transaction.

Scenario: User creates a SELL transaction successfully
    Given user is on transaction page
    When user selects SELL
    And enters valid quantity and price
    And submits transaction
    Then transaction should be created successfully