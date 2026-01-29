package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class BuySteps {

    @Given("user is on Quick Trade screen")
    public void user_is_on_quick_trade_screen() {
        // Page is already loaded by Hooks
    }


    @When("user enters quantity and price")
    public void user_enters_quantity_and_price() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='quantity-input']")
        )).clear();

        Hooks.driver.findElement(
                By.cssSelector("[data-testid='quantity-input']")
        ).sendKeys("100");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid='price-input']")
        )).clear();

        Hooks.driver.findElement(
                By.cssSelector("[data-testid='price-input']")
        ).sendKeys("123.45");
    }

    @When("user clicks Buy")
    public void user_clicks_buy() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='buy-btn']")
        )).click();
    }

    @Then("transaction response should be shown")
    public void transaction_response_should_be_shown() {
        ScreenshotUtil.capture("after_buy_click");

        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-testid='response-body']")
                ),
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-testid='response-error']")
                )
        ));

        ScreenshotUtil.capture("after_response_rendered");
    }


//    @Then("transaction response should be shown")
//    public void transaction_response_should_be_shown() {
//        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(15));
//
//        wait.until(ExpectedConditions.or(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.cssSelector("[data-testid='http-status']")
//                ),
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.cssSelector("[data-testid='response-body']")
//                ),
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.cssSelector("[data-testid='response-error']")
//                )
//        ));
//    }
}
