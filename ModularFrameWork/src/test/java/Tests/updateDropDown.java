package Tests;

import org.checkerframework.checker.units.qual.C;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class updateDropDown {


    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        //To handle the UpdatedDropDown

        driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(2000L);



        for (int i=1; i < 4; i++)
        {
            driver.findElement(By.id("hrefIncAdt")).click();
        }

        driver.findElement(By.id("btnclosepaxoption")).click();


        //To Handle the checkboxes

        Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='friendsandfamily'")).isSelected());

        System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());

        driver.findElement(By.cssSelector("input[id*='friendsandfamily'")).click();

        Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='friendsandfamily'")).isSelected());


    }
}
