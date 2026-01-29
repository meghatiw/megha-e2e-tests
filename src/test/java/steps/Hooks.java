package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


import java.time.Duration;

public class Hooks {

    public static WebDriver driver;


    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        String baseUrl = System.getProperty("baseUrl", "http://localhost:3000");
        driver.get(baseUrl);

    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                TakesScreenshot ts = (TakesScreenshot) driver;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

                // Save to file
                Path screenshotsDir = Paths.get("target/screenshots");
                Files.createDirectories(screenshotsDir);

                Path screenshotPath = screenshotsDir.resolve(
                        scenario.getName().replaceAll(" ", "_") + ".png"
                );

                Files.write(screenshotPath, screenshot);

                System.out.println("📸 Screenshot saved at: " + screenshotPath.toAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

}
