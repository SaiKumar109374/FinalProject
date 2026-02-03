package tests;

import base.BaseTest;
import pages.OffersPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OffersTest extends BaseTest {
    @Test
    public void verifyOffersPageTest() {
        OffersPage offersPage = new OffersPage(driver);
        offersPage.openOffersPage();

        // Assertions moved here
        String actualTitle = offersPage.getPageTitle();
        Assert.assertEquals(actualTitle,
                "Domestic Flights Offers | Deals on Domestic Flight Booking | Yatra.com",
                "Title did not match!");

        String actualBanner = offersPage.getBannerText();
        Assert.assertEquals(actualBanner,
                "Great Offers & Amazing Deals",
                "Banner text did not match!");
    }
}
