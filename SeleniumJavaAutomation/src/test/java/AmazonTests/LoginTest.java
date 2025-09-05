package AmazonTests;

import Base.baseTest;
import Utils.actionUtils;
import Utils.inputUtils;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class LoginTest extends baseTest {



    @Test

    public void login(){

        actionUtils actions = new actionUtils(driver);
        inputUtils input = new inputUtils(driver);

        actions.clickElement(By.id("nav-link-accountList-nav-line-1"));
        input.enterText(By.xpath("//input[@type='email']"), "7032896625");
        actions.clickElement(By.id("continue"));
        input.enterText(By.id("ap_password"), "Satya0402@");
        actions.clickElement(By.id("signInSubmit"));



    }

}
