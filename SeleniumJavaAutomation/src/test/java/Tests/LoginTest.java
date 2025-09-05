package Tests;


import com.aventstack.extentreports.Status;
import org.testng.annotations.Test;

public class LoginTest extends AddToCartTest {

    @Test(dependsOnMethods = {"Tests.AddToCartTest.verifyAdding"})
    public void verifyLogin() throws InterruptedException {

        reportUtils.createTestCase("verify Login");
        reportUtils.addTestLog(Status.INFO, "Performing Login");

        loginPage.login();
        System.out.println("Logged in");




    }
}
