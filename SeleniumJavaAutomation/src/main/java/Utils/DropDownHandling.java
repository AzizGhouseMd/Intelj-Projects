package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandling {

    private WebDriver driver;

    public void selectDropdownByVisibleText(By locator, String value) {

        Select dropdown = new Select(driver.findElement(locator));
        dropdown.selectByVisibleText(value);
    }
}
