package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HolidayPackagesPage {
    WebDriver driver;

    private By holidaysLink = By.xpath("//a[text()='Holidays']");
    private By viewDetails = By.xpath("//span[text()='View Details']");
    private By priceLocator = By.xpath("//span[@class='lato-bold mtop-5 txt-cap txt-center']");
    private By titleLocator = By.xpath("//h1");

    public HolidayPackagesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyHolidayPackages() throws InterruptedException {
        driver.findElement(holidaysLink).click();
        List<WebElement> details = driver.findElements(viewDetails);

        for (int i = 0; i < details.size(); i++) {
            details.get(i).click();


            Thread.sleep(2000); // 2 seconds pause

            Set<String> WindowId = driver.getWindowHandles();
            List<String> WindowList1 = new ArrayList<>(WindowId);

            String child = WindowList1.get(i + 2);
            driver.switchTo().window(child);


            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(titleLocator));

            WebElement price = driver.findElement(priceLocator);
            WebElement titl = driver.findElement(titleLocator);

            System.out.println("Package: " + titl.getText());
            System.out.println("Price: " + price.getText());

            driver.switchTo().window(WindowList1.get(1));
        }
    }
}