package com.megha.bank.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.assertj.core.api.Assertions.assertThat;

public class UiSteps {

    private WebDriver driver;
    private String lastMtHeader;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // Run headless by default for CI; change if you want to see the browser
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("the UI is available")
    public void the_ui_is_available() throws Exception {
        driver.get("http://localhost:3000");
        // simple check page loaded
        Thread.sleep(500);
        assertThat(driver.getTitle()).contains("Megha");
    }

    @When("I submit a BUY trade with reference \"([^\"]*)\", instrument \"([^\"]*)\", quantity \"([^\"]*)\", price \"([^\"]*)\"")
    public void submit_buy(String reference, String instrument, String quantity, String price) throws Exception {
        driver.get("http://localhost:3000");
        // fill inputs by placeholder attributes
        WebElement ref = driver.findElement(By.cssSelector("input[placeholder='Trade Ref']"));
        WebElement inst = driver.findElement(By.cssSelector("input[placeholder='Instrument']"));
        WebElement qty = driver.findElement(By.cssSelector("input[placeholder='Quantity']"));
        WebElement prc = driver.findElement(By.cssSelector("input[placeholder='Price']"));

        ref.clear(); ref.sendKeys(reference);
        inst.clear(); inst.sendKeys(instrument);
        qty.clear(); qty.sendKeys(quantity);
        prc.clear(); prc.sendKeys(price);

        // Click BUY button (first .btn in UI)
        WebElement buyBtn = driver.findElement(By.xpath("//button[contains(text(),'Buy') or contains(.,'Buy') or contains(text(),'BUY')]") );
        buyBtn.click();
        Thread.sleep(800);

        // read MT header from response area or via fetch of header? The UI shows header in response area, so read it.
        WebElement mtElem = driver.findElement(By.xpath("//div[contains(@class,'response-area')]//div[./strong[contains(.,'MT Header')]]//div | //div[contains(@class,'response-area')]//div[.//text()[contains(.,':20:')]]"));
        String mtText = driver.findElement(By.xpath("//div[contains(@class,'response-area')]//div[.//text()[contains(.,':20:')]]")).getText();
        lastMtHeader = mtText;
    }

    @Then("I should see an MT response header containing \"([^\"]*)\"")
    public void should_see_mt_header(String expected) {
        assertThat(lastMtHeader).isNotNull();
        assertThat(lastMtHeader).contains(expected);
    }

    @Given("a BUY trade exists with reference \"([^\"]*)\"")
    public void a_buy_trade_exists(String reference) throws Exception {
        // create via UI
        submit_buy(reference, "INFY", "5", "50.0");
    }

    @When("I cancel the trade with reference \"([^\"]*)\"")
    public void cancel_trade(String reference) throws Exception {
        driver.get("http://localhost:3000");
        WebElement ref = driver.findElement(By.cssSelector("input[placeholder='Trade Ref']"));
        ref.clear(); ref.sendKeys(reference);
        WebElement cancelBtn = driver.findElement(By.xpath("//button[contains(text(),'Cancel') or contains(.,'Cancel')]") );
        cancelBtn.click();
        Thread.sleep(800);
        String mtText = driver.findElement(By.xpath("//div[contains(@class,'response-area')]//div[.//text()[contains(.,':20:')]]")).getText();
        lastMtHeader = mtText;
    }
}
