Here is the Java code for your step definitions and scenarios. I have used Selenium WebDriver to interact with browser, but you can use any other suitable tool or library as per requirement of project requirements (like Cucumber-JVM). 

```java
import org.openqa.selenium.WebElement;
import cucumber.api.java.*;
import static cucumber.api.Matchers.*;
import java.util.List;
import org.junit.runner.RunWith;
import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
 
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources", glue={"com.meghabank"}, tags={}, dryRun=false, strict=true ) //pass your feature file path here and also pass the browser type as per requirement (like chrome or firefox). 
public class RunCucumberTest {  
}   
```    
In step definitions:
1. Given I navigate through MeghaBank's home page by selecting 'id':root, name:'viewport'. -> This is done using WebDriver instance to perform actions on browser window/tab as per requirement (like clicking button or filling input field).  Here `WebElement` represents a single element in the webpage.
2. When Clicking "Buy" Button with selector '#button[contains(text(),'callApi('BUY')}) disabled={loading}] and Inputting required product into text field named as <input_field> using Gherkin syntax ->  This is done by finding element based on the given CSS Selector, entering value in input fields.
3. Then I should see a success message within class '.success-message'. – >This step verifies if expected result matches actual results after performing actions (like clicking button or filling inputs). Here `WebElement` represents an action performed by user on webpage and can be used to find the element in DOM using WebDriver instance.
4. When refresh page -> This is done when browser window/tab refreshes, so that we get latest data from server after each operation (like clicking button or filling inputs).  Here `WebElement` represents a single action performed by user on webpage and can be used to find the element in DOM using WebDriver instance.
5. Excepture: If input is not valid -> This step verifies if expected result matches actual results after performing actions (like clicking button or filling inputs). Here `WebElement` represents an error message displayed by user on webpage and can be used to find the element in DOM using WebDriver instance for validation purpose.
6. Then I should see same success/failure messages again within class '.alert-danger'. –> This step verifies if expected result matches actual results after performing actions (like clicking button or filling inputs). Here `WebElement` represents an action performed by user on webpage and can be used to find the element in DOM using WebDriver instance.
7. When refresh page ->  After each test case, this is done when browser window/tab refreshes so that we get latest data from server after performing actions (like clicking button or filling inputs).  Here `WebElement` represents a single action performed by user on webpage and can be used to find the element in DOM using WebDriver instance.
8. Then I am logged out of website -> This step verifies if expected result matches actual results when browser window/tab refreshes, so that we get latest data from server after performing actions (like clicking button or filling inputs).  Here `WebElement` represents a single action performed by user on webpage and can be used to find the element in DOM using WebDriver instance.