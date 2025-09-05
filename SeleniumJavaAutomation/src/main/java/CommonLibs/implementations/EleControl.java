package CommonLibs.implementations;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class EleControl {

    WebDriver driver;
    private JavascriptExecutor js;
    private Actions actions;
    private WebDriverWait wait;

    //Initializing the Driver
    public EleControl(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Initialize WebDriverWait with a timeout of 10 seconds
    }


    //Clicking Element
    public void clickElement(WebElement element) {
        element.click();
    }

    public void clear(WebElement element) {
        element.clear();
    }

    public void setText(WebElement element, String text) {
        element.sendKeys(text);
    }

    public boolean isEnabled(WebElement element) {
        return element.isEnabled();
    }

    public boolean isDisplayed(WebElement element) {
        return element.isDisplayed();
    }

    public void acceptAlert() { driver.switchTo().alert().accept();}

    public void getTextFromAlert() {
        driver.switchTo().alert().getText();
    }

    public void pressEnter(WebElement element) {
        element.sendKeys(Keys.ENTER);
    }

    public void selectDropdownByVisibleText(WebElement element, String value){
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(value);
    }

    public void pressDown(WebElement element){
        element.sendKeys(Keys.DOWN);
    }

    public void pressTab(WebElement element){
        element.sendKeys(Keys.TAB);
    }


    public void scrollToElement(WebElement element){
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void waitForElementClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForElementVisible(WebElement element){
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void implicitWait(int elementDirectionTime){
        driver.manage().timeouts().implicitlyWait(elementDirectionTime, TimeUnit.SECONDS);
    }

    public void presenceOfElement(By element){
        wait.until(ExpectedConditions.presenceOfElementLocated(element));
    }

    public void WindowHandles(){

        String MainWindowHandle = driver.getWindowHandle();
        Set<String> allWindowHandles = driver.getWindowHandles();
        for (String handle : allWindowHandles) {
            if (!handle.equals(MainWindowHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

}
