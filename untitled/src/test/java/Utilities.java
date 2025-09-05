import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class Utilities {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();

        driver.get(" https://www.irctc.co.in/nget/train-search");

        /*driver.findElement(By.xpath("//button[text()='OK']")).click();*/


        WebElement Search =driver.findElement(By.xpath("//input[@class='ng-tns-c57-8 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted'] "));
        Search.sendKeys(" MGR CHENNAI CTL - MAS ");
        Thread.sleep(1000);
        Search.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(1000);
        Search.sendKeys(Keys.TAB);
        Thread.sleep(1000);

        WebElement to = driver.findElement(By.xpath("//input[@class='ng-tns-c57-9 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted']"));
        to.sendKeys(" SECUNDERABAD JN - SC ");
        Thread.sleep(1000);
        to.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(1000);
        to.sendKeys(Keys.TAB);
        Thread.sleep(1000);

        WebElement date = driver.findElement(By.xpath("//a[text()='31']"));
        date.click();

        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[text()='Search']")).click();

        Thread.sleep(1000);


        driver.findElement(By.xpath("//*[@id='divMain']/div/app-train-list/div[4]/div/div[5]/div[4]/div[1]/app-train-avl-enq/div[1]/div[5]/div[1]/table/tr/td[1]/div")).click();


        //driver.findElement(By.xpath("//*[@id=\"divMain\"]/div/app-train-list/div[4]/div/div[5]/div[1]/div[1]/app-train-avl-enq/div[1]/div[7]/div[1]/div[3]/table/tr/td[3]/div")).click();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id='divMain']/div/app-train-list/div[4]/div/div[5]/div[3]/div[1]/app-train-avl-enq/div[2]/div/span/span/button[1]")).click();
		/* List<WebElement> trainElements =  driver.findElements(By.className("col-sm-5 col-xs-11 train-heading"));
		 System.out.println(trainElements.size());
		 int train = trainElements.size();

		/* List<WebElement> col =  driver.findElements(By.xpath("//*[@id=\"divMain\"]/div/app-train-list/div[4]/div/div[5]/div[1]/div[1]/app-train-avl-enq/div[1]/div[5]/div[1]/table/tr/td"));
		 System.out.println(col.size());
		 int colsize = col.size();*/
    }


}
