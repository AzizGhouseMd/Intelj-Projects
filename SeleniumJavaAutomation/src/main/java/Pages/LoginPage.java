package Pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    @FindBy(id = "ap_email")
    private WebElement username1;

    @FindBy(id="ap_email_login")
    private WebElement username2;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement ContinueButton;

    @FindBy(xpath = "//input[@id='ap_password']")
    private WebElement Password;

    @FindBy(linkText = "Didn't receive the OTP?")
    private WebElement OTP;

    @FindBy(xpath = "//*[contains(@value,'SMS')]")
    private WebElement SMS;

    @FindBy(id = "auth-send-code")
    private WebElement sendOTP;

    @FindBy(id = "auth-signin-button")
    private WebElement SignInOtp;

    @FindBy(css = "#signInSubmit")
    private WebElement signIn;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }


    public void login() throws InterruptedException {


        try{
            eleControl.setText(username1, "9110720828");
        }catch (NoSuchElementException exception){
            eleControl.setText(username2, "9110720828");
        }

        eleControl.clickElement(ContinueButton);

        eleControl.setText(Password, "Bajjiaziz@786");
        eleControl.clickElement(signIn);

    }
}
