package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage extends BasePage {

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchTextBox;

    @FindBy(xpath = "//span[normalize-space()='POCO C61 Ethereal Blue 4GB RAM 64GB ROM']")
    private WebElement selectMoible;

    @FindBy(xpath = "//span[@id='productTitle']")
    private WebElement productTitle;

    @FindBy(xpath = "//div[@class='a-section a-spacing-none a-padding-none']//input[@id='add-to-cart-button']")
    private WebElement addToCart;

    @FindBy(xpath = "//input[@aria-labelledby='attach-sidesheet-view-cart-button-announce']")
    private WebElement showItem;

    @FindBy(xpath = "//input[@name='proceedToRetailCheckout']")
    private WebElement Proceed;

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

    public AddToCartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void search(String searchBox) {
        eleControl.setText(searchTextBox, searchBox);
        eleControl.pressEnter(searchTextBox);
    }

    public void adding() {
        eleControl.clickElement(selectMoible);
    }

    public void clickingMobile() {
        eleControl.WindowHandles();
        eleControl.clickElement(productTitle);
        eleControl.clickElement(addToCart);
    }

    public void showCartItems() {
        eleControl.waitForElementClickable(showItem);
        eleControl.clickElement(showItem);
        eleControl.clickElement(Proceed);
    }

    /*
     void login() throws InterruptedException {

       try{
           eleControl.setText(username1, "9110720828");
       }catch (NoSuchElementException exception){
           eleControl.setText(username2, "9110720828");
       }

        eleControl.clickElement(ContinueButton);

        eleControl.setText(Password, "Bajjiaziz@786");
        eleControl.clickElement(signIn);

        //eleControl.clickElement(OTP);
        //eleControl.clickElement(SMS);
        //eleControl.clickElement(sendOTP);

        //Thread.sleep(25000);

        //eleControl.clickElement(SignInOtp);
  }

     */
}
