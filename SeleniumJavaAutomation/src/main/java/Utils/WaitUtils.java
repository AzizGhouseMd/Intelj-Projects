package Utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    public WebDriver driver;
    public WebDriverWait wait;



    // Constructor to initialize WebDriver and WebDriverWait
    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        //this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void explictyWaits(WebDriver driver, int timeSeconds, By locator){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeSeconds));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }


    // 1. Wait for an Element to Be Visible
    public void waitForElementVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // 2. Wait for an Element to Be Clickable
    public void waitForElementClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // 3. Wait for an Element to Be Present in the DOM
    public WebElement waitForElementPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // 4. Wait for an Element to Disappear
    public boolean waitForElementToDisappear(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // 5. Wait for a Page Title to Contain a Specific Text
    public boolean waitForTitleContains(String title) {
        return wait.until(ExpectedConditions.titleContains(title));
    }

    // 6. Wait for an Alert to Be Present
    public Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }




}
