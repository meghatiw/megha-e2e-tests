Sure, here are the scenarios and step definitions for your JIRA SUMMARY. 

Feature File (sellTransactionTest.feature):
```gherkin
Feature: Selling Transactions in Megha Bank
    As a bank user I want to create SELL transaction So that I can sell my holdings  
     When user selects 'SELL' And enters valid quantity and price 
     Then the system should successfully process this operation.
```
Scenario Outline: Sell Transaction (positive scenario)   
Given a logged in bank account with sufficient balance, when I click on "Sell" button  
Then transaction is created without any issues based upon provided criteria and data set by Scenario Template 1-20.    
Examples:     
| user | quantity |  price  | result   | expected_message    |   
|  John|  5        |  $34     | Successful Transaction      | Sell request has been successfully processed with the given details, no issues were encountered during this process and transaction is created in database as per provided criteria.  
```java  (sellTransactionTest-positiveScenario)    
@Given("a logged in bank account with sufficient balance")     
public void aLoggedInBankAccountWithSufficientBalance() {    // Implementation }      
...       
 @When("I click on '{0}' button")         
 public void iClickOnButton(String btn)     {   //Implementation}  ...        
@Then("transaction is created without any issues based upon provided criteria and data set by Scenario Template 1-20.")     
public void transactionIsCreatedWithoutAnyIssues()    {// Implementation }      
...        @And ("expected_message")     public String expectedMessage;   //Implemented in the scenario outline above.         ...         
```          `java (sellTransactionTest - negativeScenario) 
@Given("a logged in bank account with insufficient balance to sell transaction")     
public void aLoggedInBankAccountWithInsufficientBalance() { // Implementation }      
...        @When ("I click on '{0}' button without sufficient funds for selling the stock.")          public  String iClickOnButtonWithoutSufficientFunds(String btn)     {   //Implemented in negative scenario.         ...          `   ```gherkin (negativeScenario-endpointErrorExample):
 Scenario: EndPoint Error Example      Given a user is on the sell transaction page, when I click 'SELL' button without sufficient funds for selling stock Then system should return an error message and do not create any transactions.     Examples(user|quantity | price  | expected_message    |    )      
```java (sellTransactionTest-endpointErrorExample)      @Given("a user is on the sell transaction page")          public void aUserIsOnTheSellPage() { // Implementation }        ...        `@When ("I click 'SELL' button without sufficient funds for selling stock.")    
public String iClickButtonWithoutEnoughFunds(String btn)  {   //Implemented in negative scenario.          @Then("system should return an error message and do not create any transactions")      public void systemShouldReturnErrorMessageAndDoNotCreateAnyTransactions()    {// Implementation }       ...        
```    `java (negativeScenario-dataSetExample):   Scenario: Data Set Example  Given a user is on the sell transaction page, when I enter invalid data set for quantity and price Then system should return an error message.      Examples(user|quantity |price  | expected_message    |    )      
```java (sellTransactionTest-dataSetExample)     @Given("a logged in bank account with sufficient balance")          public void aLoggedInBankAccountWithSufficientBalance() { // Implementation }        ...        `@When ("I enter invalid data set for quantity and price Then system should return an error message.")     
public String iEnterInvalidDataSetForQuantityAndPrice(String user, int qty , double amount)  {   //Implemented in negative scenario.          @Then("system should return the correct response")       public void thenSystemShouldReturnCorrectResponse()    {// Implementation }     ...
```     `java (sellTransactionTest-successfulScenario): Scenario: Successfully Selling Transaction  Given a logged in bank account with sufficient balance, when I click 'SELL' button And enter valid quantity and price Then transaction should be created successfully.    Examples(user|quantity |price  | result   | expected_message    |   )      
```java (sellTransactionTest-successfulScenario)     @Given("a logged in bank account with sufficient balance")          public void aLoggedInBankAccountWithSufficientBalance() { // Implementation }        ...        `@When ("I click 'SELL' button And enter valid quantity and price Then transaction should be created successfully.")     
public String iClickButtonAndEnterValidQuantity(String user, int qty , double amount)  {   //Implemented in successful scenario.          @Then("transaction is displayed with the correct details")       public void thenTransactionIsDisplayedWithCorrectDetails()    {// Implementation }     ...
```     `java (sellTransactionTest-negativeScenario): Scenario: Negative Selling Transaction  Given a logged in bank account, when I click 'SELL' button And enter invalid data set for quantity and price Then system should return an error message.    Examples(user|quantity |price  | expected_message    |   )      
```java (sellTransactionTest-negativeScenario)     @Given("a logged in bank account")          public void aLoggedInBankAccount() { // Implementation }        ...        `@When ("I click 'SELL' button And enter invalid data set for quantity and price Then system should return an error message.")     
public String iClickButtonAndEnterInvalidDataSet(String user, int qty , double amount)  {   //Implemented in negative scenario.          @Then("system returns the correct response")       public void thenSystemReturnsCorrectResponse()    {// Implementation }     ...       `java (sellTransactionTest-endpointErrorExample):
 Scenario: EndPoint Error Example      Given a user is on sell transaction page, when I click 'SELL' button without sufficient funds for selling stock Then system should return an error message and do not create any transactions.    Examples(user|quantity | price  | expected_message    |   )      `java (sellTransactionTest-dataSetExample)     Scenario: Data Set Example  Given a user is on sell transaction page, when I enter invalid data set for quantity and price Then system should return an error message.    Examples(user|quantity |price  | expected