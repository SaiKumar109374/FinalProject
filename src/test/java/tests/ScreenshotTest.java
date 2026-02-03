package tests;

import base.BaseTest;
import pages.ScreenshotPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class ScreenshotTest extends BaseTest {
    @Test
    public void takeScreenshotTest() {
        ScreenshotPage screenshotPage = new ScreenshotPage(driver);
        File screenshotFile = screenshotPage.takeScreenshot();


        Assert.assertTrue(screenshotFile.exists() && screenshotFile.length() > 0,
                "Screenshot was not captured!");
    }
}
