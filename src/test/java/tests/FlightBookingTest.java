
package tests;

import base.BaseTest;
import pages.HomePage;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest {

    @Test
    public void flightSearchWithNewTab() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.clickFlights();

        // Open new tab
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open('https://www.google.com','_blank');");

        Thread.sleep(3000);
    }
}
