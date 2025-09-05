package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ScrollUtils {

    private WebDriver driver;
    private JavascriptExecutor js;
    private Actions actions;

    // Constructor to initialize WebDriver, JavaScriptExecutor, and Actions
    public ScrollUtils(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
    }

    // 1. Scroll Down by Pixels
    public void scrollDownByPixels(int pixels) {
        js.executeScript("window.scrollBy(0," + pixels + ");");
    }

    // 2. Scroll Up by Pixels
    public void scrollUpByPixels(int pixels) {
        js.executeScript("window.scrollBy(0,-" + pixels + ");");
    }

    // 3. Scroll to a Specific Element
    public void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // 4. Scroll to Bottom of the Page
    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // 5. Scroll to Top of the Page
    public void scrollToTop() {
        js.executeScript("window.scrollTo(0, 0);");
    }

    // 6. Scroll Using Actions Class
    public void scrollUsingActions(int xOffset, int yOffset) {
        actions.scrollByAmount(xOffset, yOffset).perform();
    }

    // 7. Scroll by a Specific Pixel Amount
    public void scrollByPixels(int x, int y) {
        js.executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }

    // 8. Scroll Horizontally by a Specific Pixel Amount
    public void scrollHorizontally(int x) {
        js.executeScript("window.scrollBy(arguments[0], 0);", x);
    }


}
