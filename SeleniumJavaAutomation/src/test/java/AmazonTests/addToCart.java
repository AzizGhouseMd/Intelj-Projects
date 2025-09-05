package AmazonTests;

import Base.baseTest;
import Utils.*;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.util.Set;

public class addToCart extends baseTest {

    @Test
    public void addingItem() throws InterruptedException {

        inputUtils input = new inputUtils(driver);
        actionUtils actions = new actionUtils(driver);
        ScrollUtils scroll = new ScrollUtils(driver);
        WaitUtils wait = new WaitUtils(driver);
        KeyboardUtils keyboard = new KeyboardUtils(driver);

        //Search the product

        input.enterText(By.id("twotabsearchtextbox"), "iPhone 15");
        input.pressEnter(By.id("twotabsearchtextbox"));
        wait.explictyWaits(driver, 10, By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']"));
        scroll.scrollToElement(By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']"));
        actions.clickElement(By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']"));

        // Handling the Windows

        String mainWindowHandle = driver.getWindowHandle();
        System.out.println("Main Window Handle : " + mainWindowHandle);
        Set<String> allWindowHandles = driver.getWindowHandles();
        System.out.println("All Window Handles : " + allWindowHandles);

        for (String handle : allWindowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        //Login the Amazon page
        actions.clickElement(By.xpath("//div[@class='a-section a-spacing-none a-padding-none']//input[@id='add-to-cart-button']"));
        wait.explictyWaits(driver, 10, By.xpath("//*[@id='attach-sidesheet-view-cart-button']/span/input"));
        wait.waitForElementClickable(By.xpath("//*[@id='attach-sidesheet-view-cart-button']/span/input"));
        actions.clickElement(By.xpath("//*[@id='attach-sidesheet-view-cart-button']/span/input"));
        actions.clickElement(By.xpath("//*[@id='sc-buy-box-ptc-button']/span/input"));
        wait.waitForElementVisible(By.xpath("//input[@type='email']"));
        input.enterText(By.xpath("//input[@type='email']"), "8919129906");
        actions.clickElement(By.id("continue"));



        // Authenticating the OTP
        wait.explictyWaits(driver, 20, By.xpath("//*[@id='cvf-submit-otp-button']/span/input"));
        Thread.sleep(10000);
        actions.clickElement(By.xpath("//*[@id='cvf-submit-otp-button']/span/input"));

        //Clicking on the Shipping Address
        wait.waitForElementClickable(By.xpath("//span[@id='shipToThisAddressButton']/span/input"));
        actions.clickElement(By.xpath("//span[@id='shipToThisAddressButton']/span/input"));



    }
}
