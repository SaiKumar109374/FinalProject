package tests;

import base.BaseTest;
import pages.HolidayPackagesPage;
import org.testng.annotations.Test;

public class HolidayPackagesTest extends BaseTest {
    @Test
    public void verifyHolidayPackagesTest() throws InterruptedException {
        test = extent.createTest("Holiday Packages Test");
        HolidayPackagesPage holidayPage = new HolidayPackagesPage(driver);
        holidayPage.verifyHolidayPackages();
        test.pass("Holiday packages verified successfully");
    }
}