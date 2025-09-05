package DropDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class EndToEndDropDowns {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        //To Handle the Auto Select

        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(3000);

        List <WebElement> options = driver.findElements(By.cssSelector("li[class=ui-menu-item] a"));

        for (WebElement option : options){
            if(option.getText().equalsIgnoreCase("India")){
                option.click();
                break;
            }
        }

        //To Handle the Radio buttons of the flight
        driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_0")).click();

        //To handle the from and to
        driver.findElement(By.cssSelector("#ctl00_mainContent_ddl_originStation1_CTXT")).click();
        driver.findElement(By.xpath("//a[@value='MAA']")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='CCU']")).click();

        //To Handle the Calendar
        driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();

        //To Handle the Passengers

        driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(2000L);

        for (int i=1; i<4; i++){
            driver.findElement(By.cssSelector("#hrefIncAdt")).click();
        }

        driver.findElement(By.cssSelector("#btnclosepaxoption")).click();

        //To Handle the Currency

        WebElement staticDropDown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

        Select dropdown = new Select(staticDropDown);
        dropdown.selectByIndex(2);

        //To Handle the CheckBox

        driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).click();

        //To Handle the Search

        driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();



    }
}
