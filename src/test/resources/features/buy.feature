Feature: Buy trade via UI
  As a user of Megha Bank UI
  I want to submit a buy trade and receive an MT ACK

  Scenario: Submit a BUY trade and receive ACK header
    Given the UI is available
    When I submit a BUY trade with reference "TR-E2E-1", instrument "INFY", quantity "10", price "100.50"
    Then I should see an MT response header containing ":20:TR-E2E-1"
