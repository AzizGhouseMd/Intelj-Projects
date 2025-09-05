package Pages;

import CommonLibs.implementations.EleControl;
import org.openqa.selenium.WebDriver;

public class BasePage {

    WebDriver driver;

    public EleControl eleControl;

    public BasePage(WebDriver driver){
        this.driver = driver;
        eleControl = new EleControl(driver);
    }


}
