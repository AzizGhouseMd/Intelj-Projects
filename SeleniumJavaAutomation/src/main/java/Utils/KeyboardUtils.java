package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KeyboardUtils {

    private WebDriver driver;
    private Actions actions;
    private WebDriverWait wait;


    //Using Constructor to Intilize the WebDriver and Actions
    public KeyboardUtils(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }


    public void pressDown(By locator){
        driver.findElement(locator).sendKeys(Keys.DOWN);
    }

    //1. To press Enter
    public void pressEnter(By locator) {
        driver.findElement(locator).sendKeys(Keys.ENTER);
    }

    //2. To press Tab
    public void pressTab(By locator) {
        driver.findElement(locator).sendKeys(Keys.TAB);
    }

    //3. To press BackSpace
    public void pressBackSpace(By locator) {
        driver.findElement(locator).sendKeys(Keys.BACK_SPACE);
    }

    //4. Press Esc key
    public void pressEscape() {
        actions.sendKeys(Keys.ESCAPE).perform();
    }



    // 5. Perform Ctrl + A (Select All)
    public void selectAll(By locator) {
        driver.findElement(locator).sendKeys(Keys.chord(Keys.CONTROL, "a"));
    }

    // 6. Perform Ctrl + C (Copy)
    public void copyText(By locator) {
        driver.findElement(locator).sendKeys(Keys.chord(Keys.CONTROL, "c"));
    }

    // 7. Perform Ctrl + V (Paste)
    public void pasteText(By locator) {
        driver.findElement(locator).sendKeys(Keys.chord(Keys.CONTROL, "v"));
    }

    // 8. Perform Shift + Tab (Reverse Tab)
    public void shiftTab(By locator) {
        driver.findElement(locator).sendKeys(Keys.chord(Keys.SHIFT, Keys.TAB));
    }

    // 9. Simulate Typing Using Actions Class
    public void typeText(By locator, String text) {
        WebElement element = driver.findElement(locator);
        actions.sendKeys(element, text).perform();
    }
}
