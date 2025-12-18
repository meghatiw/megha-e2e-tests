Feature: Cancel trade via UI
  Scenario: Cancel an existing trade
    Given the UI is available
    And a BUY trade exists with reference "TR-E2E-2"
    When I cancel the trade with reference "TR-E2E-2"
    Then I should see an MT response header containing ":20:TR-E2E-2"
