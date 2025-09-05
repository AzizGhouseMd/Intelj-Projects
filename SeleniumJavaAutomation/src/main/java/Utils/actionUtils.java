package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.PublicKey;

public class actionUtils {

    public WebDriver driver;


    // Constructor to initialize WebDriver, JavaScriptExecutor, and Actions
    public actionUtils(WebDriver driver) {
        this.driver = driver;

    }
    // to Click the element
    public void clickElement(By locator) {
        WebElement element = driver.findElement(locator);
        element.click();
    }

}
