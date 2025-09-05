package AmazonTests;

import Base.baseTest;
import Utils.ScrollUtils;
import Utils.WaitUtils;
import Utils.actionUtils;
import Utils.inputUtils;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Search extends baseTest {
    @Test (priority = 1)
    public void search(){



        inputUtils input = new inputUtils(driver);
        actionUtils actions = new actionUtils(driver);
        ScrollUtils scroll = new ScrollUtils(driver);
        WaitUtils wait = new WaitUtils(driver);

        input.enterText(By.id("twotabsearchtextbox"), "iPhone 15");
        input.pressEnter(By.id("twotabsearchtextbox"));
        wait.explictyWaits(driver, 10, By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']"));
        scroll.scrollToElement(By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']"));
        actions.clickElement(By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']"));





    }
}
