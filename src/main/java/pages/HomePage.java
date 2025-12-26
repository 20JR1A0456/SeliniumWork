
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    By flightsTab = By.xpath("//a[contains(text(),'Flights')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFlights() {
        driver.findElement(flightsTab).click();
    }
}
