package steps;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static void capture(String name) {
        try {
            TakesScreenshot ts = (TakesScreenshot) Hooks.driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

            Path screenshotsDir = Paths.get("target/screenshots");
            Files.createDirectories(screenshotsDir);

            Path screenshotPath = screenshotsDir.resolve(name + ".png");
            Files.write(screenshotPath, screenshot);

            System.out.println("📸 Screenshot saved: " + screenshotPath.toAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
