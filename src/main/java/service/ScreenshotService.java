package service;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotService {
    public static void takeScreenshot(String docker, String fileName, int h, WebDriver driver){
        try {
            byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path outputPath = Paths.get(docker, fileName + h + ".png");
            Files.createDirectories(outputPath.getParent());
            Files.write(outputPath, screenshotBytes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
