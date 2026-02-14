## Feature: Create BUY Transaction for Megha Bank

In order to facilitate a successful transaction with Megha Bank, we need to create a Gherkin scenario that covers the following acceptance criteria (AC):

1. Successful BUY Transaction
2. Insufficient Balance Handling
3. Invalid Input Validation

### Scenario: AC1 - Successful BUY Transaction

Given I am on the Megha Bank homepage  
When I enter valid amount and select a valid product  
And click "callApi('BUY')} disabled={loading}>Buy" button  
Then I should see a successful transaction message  
And my account balance should be updated accordingly

### Scenario: AC2 - Insufficient Balance Handling

Given I am on the Megha Bank homepage  
When I enter an amount greater than my current balance  
And click "callApi('BUY')} disabled={loading}>Buy" button  
Then I should see an insufficient balance message  
And my account balance should not be updated

### Scenario: AC3 - Invalid Input Validation

Given I am on the Megha Bank homepage  
When I enter invalid amount or select an invalid product  
And click "callApi('BUY')} disabled={loading}>Buy" button  
Then I should see an error message indicating invalid input  
And my account balance should not be updated