package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OffersPage {
    WebDriver driver;

    private By closePopup = By.xpath("//img[@alt='cross']");
    private By viewAllOffers = By.xpath("//div[text()='View all offers']");
    private By heading = By.xpath("//h2");

    public OffersPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openOffersPage() {
        driver.findElement(closePopup).click();

        WebElement ele = driver.findElement(viewAllOffers);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(viewAllOffers));

        ele.click();

        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
    }


    public String getPageTitle() {
        return driver.getTitle();
    }


    public String getBannerText() {
        return driver.findElement(heading).getText();
    }
}
