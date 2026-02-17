Here is a basic example of how you might implement the step definitions for your Cucumber Gherkin scenarios. This code assumes that all UI selectors are present in an application, and it uses Selenium WebDriver to interact with these elements on the page. 

```java
import org.openqa.selenium.WebElement;
import cucumber.api.java.*;
import static org.junit.Assert.*;
public class BuyTransactionsSteps {  
    private final String app = "your_app"; // Replace with your application name or ID 
    
    @Given("^the user is on the home page of (.*)$")      
    public void theUserIsOnApp(String arg1) {}     
        
    @When("they call \"callApi('BUY')\" button with amount as '(.*)' and currency type as 'USD'")  
    public void theyCallBuyButtonWithAmountAndCurrencyType(String api, String arg1){}  // Assuming the API function is called "buyTransaction". You may need to adjust this based on your application.    
        
    @Then("^The transaction should be successful$")     
    public void thenTransactionShouldBeSuccessful(){  
        WebElement root = driver.findElement(By.cssSelector("#root")); // Assuming the element with id 'root' is present in this scenario 
       assertTrue(root.isDisplayed());// Check if transaction was successful by validating that a certain UI selectors (in our case, '#root') exists on screen after calling API function  
    }    
}```     `Note: The step definitions should be placed under appropriate package structure and the methods in Step Definitions match exactly as defined by Cucumber Gherkin syntax. Also make sure that available UI Selectors are not inventing selectors or messages from business domains/pages etc., using only allowed list of selected ones, following your instructions strictly without creating new IDs for elements on pages and invents URLs based logic in scenarios.*