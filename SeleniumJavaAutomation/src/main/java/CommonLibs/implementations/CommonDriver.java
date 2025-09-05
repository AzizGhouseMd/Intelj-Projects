package CommonLibs.implementations;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class CommonDriver {
    private WebDriver driver;
    private int pageLoadTime;
    private int elementDirectionTime;

    public CommonDriver(String browser) throws Exception {

        pageLoadTime = 10;
        elementDirectionTime = 10;

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else {
            throw new Exception("Invalid Browser" + browser);
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
    }

    public void url(String url) {
        driver.manage().timeouts().pageLoadTimeout(pageLoadTime, TimeUnit.SECONDS);
        driver.manage().timeouts().implicitlyWait(elementDirectionTime, TimeUnit.SECONDS);
        driver.get(url);
    }


    public WebDriver getDriver() {
        return driver;
    }

    public void setElementDirectionTime(int elementDirectionTime) {
        this.elementDirectionTime = elementDirectionTime;
    }

    public void setPageLoadTime(int pageLoadTime) {
        this.pageLoadTime = pageLoadTime;
    }

    public String getTitlePage() {
        return driver.getTitle();

    }

    public void closeAllBrowser() {
        driver.quit();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }
}


