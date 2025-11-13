package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, ITestResult result) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String dest = "screenshots/" + result.getName() + ".png";
        try {
            Files.createDirectories(new File("screenshots").toPath());
            Files.copy(src.toPath(), new File(dest).toPath());
            Reporter.log("Saved screenshot: " + dest, true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
