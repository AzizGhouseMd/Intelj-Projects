package Tests;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTests {


    @Test
    public void verifySearch() {

        reportUtils.createTestCase("Verify Search");
        reportUtils.addTestLog(Status.INFO, "Performing Search");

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

        searchPage.search("Mobiles");


//        String expectTitle = "Amazon.in : Mobiles";
//        String actualTitle = Cmmdriver.getTitlePage();
//
//        Assert.assertEquals(actualTitle, expectTitle);
//
//        System.out.println(actualTitle);


    }
}
