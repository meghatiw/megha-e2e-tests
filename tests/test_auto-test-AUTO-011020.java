Here are the Selenium Java step definitions based on your Gherkin scenarios:

```java
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;

public class BuyTransactionSteps {
    private WebDriver driver; // Assuming you have a WebDriver instance available

    public BuyTransactionSteps(WebDriver driver) {
        this.driver = driver;
    }

    @Given("I am on the Megha Bank homepage")
    public void i_am_on_the_Megha_Bank_homepage() {
        // Assuming you have a URL for the homepage
        String url = "https://www.meghabank.com"; 
        driver.get(url);
    }

    @When("I enter valid amount and select a valid product")
    public void i_enter_valid_amount_and_select_a_valid_product() {
        // Assuming the CSS selector for the input field is '.input'
        driver.findElement(By.cssSelector(".input")).sendKeys("100"); 
        
        // Assuming the CSS selector for the product dropdown is '.controls'
        driver.findElement(By.cssSelector(".controls")).click();
    }

    @And("I click {string} button")
    public void i_click_button(String buttonText) {
        // Assuming the CSS selector for the 'Buy' button is 'button:contains("callApi('BUY\')} disabled={loading}>Buy")'
        driver.findElement(By.cssSelector("button:contains(\"" + buttonText + "\")")).click(); 
    }

    @Then("I should see a successful transaction message")
    public void i_should_see_a_successful_transaction_message() {
        // Assuming the CSS selector for the success message is '.response-area'
        String actualMessage = driver.findElement(By.cssSelector(".response-area")).getText(); 
        
        // Assert that the expected message matches the actual message
    }

    @And("my account balance should be updated accordingly")
    public void my_account_balance_should_be_updated_accordingly() {
        // Assuming there is a method to get the current balance and it returns an integer value
        int newBalance = getCurrentBalance(); 
        
        // Assert that the new balance is as expected (you would need to know what the expected balance should be)
    }
}
```
Please replace `getCurrentBalance()` with your own method for getting the current account balance. The actual message you expect in the success message and the way to get it will depend on how your application displays this information. 

This code assumes that you have a WebDriver instance available, which is usually done by setting up a Selenium WebDriver in your test setup. If not, please provide more context or ask for help with setting up a WebDriver.