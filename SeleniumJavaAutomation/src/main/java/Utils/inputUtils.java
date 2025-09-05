package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class inputUtils {

    public WebDriver driver;

    public inputUtils(WebDriver driver) {
        this.driver = driver;
    }

    // Constructor to initialize WebDriver


    // 1. Enter Text in a Field
    public void enterText(By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();// Clear existing text
        element.click();
        element.sendKeys(text);
    }

    // 2. Clear Text Field
    public void clearText(By locator) {
        driver.findElement(locator).clear();
    }

    // 3. Press Enter Key
    public void pressEnter(By locator) {
        driver.findElement(locator).sendKeys(Keys.ENTER);
    }

    // 4. Simulate Copy-Paste Action (Ctrl+C, Ctrl+V)
    public void copyPaste(By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.sendKeys(text);
        element.sendKeys(Keys.CONTROL, "a");  // Select All
        element.sendKeys(Keys.CONTROL, "c");  // Copy
        element.sendKeys(Keys.CONTROL, "v");  // Paste
    }

    // 5. Simulate Typing with Delay (Slow Typing Effect)
    public void typeSlowly(By locator, String text, int delayMillis) throws InterruptedException {
        WebElement element = driver.findElement(locator);
        element.clear();
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            Thread.sleep(delayMillis);  // Delay between keystrokes
        }
    }
}
