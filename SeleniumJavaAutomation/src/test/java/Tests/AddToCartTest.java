package Tests;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AddToCartTest extends SearchTest {


    @Test(dependsOnMethods = {"Tests.SearchTest.verifySearch"})
    public void verifyAdding() throws InterruptedException {

        reportUtils.createTestCase("Verify Adding to the cart");
        reportUtils.addTestLog(Status.INFO, "Performing Adding to item in cart");

        WebElement captcha = null;

        try {
            captcha = driver.findElement(By.xpath("//h4[text()='Enter the characters you see below']"));
        } catch (NoSuchElementException exception) {
            System.out.println("Captcha Element not Found");
        }

        if (captcha != null && captcha.isDisplayed()) {
            System.out.println("Captcha is Displayed and Refreshed");
            Cmmdriver.refreshPage();
        }

        // AddToCartPage.search("Mobiles");

        addToCartPage.adding();

        addToCartPage.clickingMobile();
        System.out.println("Mobile is Added to Cart");

        addToCartPage.showCartItems();
        System.out.println("Item is in Cart");

        //AddToCartPage.login();

    }
}


