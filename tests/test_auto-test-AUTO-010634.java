Based on the provided Gherkin scenario and selectors, here are the corresponding Selenium Java step definitions:

```java
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TransactionSteps {
    private WebDriver driver;
    
    public TransactionSteps() {
        System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        driver = new ChromeDriver();
    }

    public void userIsOnTransactionPage() {
        driver.get("https://yourwebsite.com/transaction_page");
    }
    
    public void userSelectsSELL() {
        driver.findElement(By.cssSelector(".btn:contains('callApi(\'SELL\')} disabled={loading}>Sell")).click();
    }
    
    public void entersValidQuantityAndPrice() {
        // Assuming quantity and price are input fields with ids 'quantity' and 'price' respectively
        driver.findElement(By.id("quantity")).sendKeys("100");  // replace "100" with your valid value
        driver.findElement(By.id("price")).sendKeys("20");   // replace "20" with your valid value
    }
    
    public void submitsTransaction() {
        // Assuming the submit button has a class 'submit'
        driver.findElement(By.cssSelector(".submit")).click();
    }
    
    public boolean transactionIsCreatedSuccessfully() {
        // This is just an example, you should replace this with your own logic to verify if the transaction was created successfully
        return true; 
    }
}
```
Please note that these are basic examples and may need to be adjusted based on your actual application structure. For instance, the `entersValidQuantityAndPrice` method assumes there are input fields with ids 'quantity' and 'price'. You should replace these with the correct selectors for your application. The same applies to the `transactionIsCreatedSuccessfully` method which is just a placeholder and you will need to implement the actual logic to verify if the transaction was created successfully.