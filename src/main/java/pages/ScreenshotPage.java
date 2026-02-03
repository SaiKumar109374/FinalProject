package pages;

import org.openqa.selenium.*;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.Files;

public class ScreenshotPage {
    WebDriver driver;

    public ScreenshotPage(WebDriver driver) {
        this.driver = driver;
    }

    public File takeScreenshot() {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File img = ts.getScreenshotAs(OutputType.FILE);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        File finalimg = new File(System.getProperty("user.dir") + "\\screenshots\\" + timestamp + ".png");

        try {
            Files.createDirectories(finalimg.getParentFile().toPath()); // ensure folder exists
            Files.copy(img.toPath(), finalimg.toPath());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return finalimg;
    }
}
