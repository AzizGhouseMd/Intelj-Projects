package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends BasePage {

   // @FindBy(xpath = "//div[@id='nav-xshop']/ul/li[2]/a")
 //   private WebElement MxPlayer;

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchTextBox;



    public SearchPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver, this);
    }

//    public void MainPage(){
//        eleControl.clickElement(MxPlayer);
//    }

    public void search(String searchBox){
        eleControl.setText(searchTextBox, searchBox);
        eleControl.pressEnter(searchTextBox);

    }


}
