package Tests;

import CommonLibs.Utils.ConfigUtils;
import CommonLibs.Utils.ReportUtils;
import CommonLibs.implementations.CommonDriver;
import Pages.AddToCartPage;
import Pages.LoginPage;
import Pages.SearchPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import java.util.Properties;

public class BaseTests {

    CommonDriver Cmmdriver;
    String url;
    WebDriver driver;

    //Importing Pages classes here
    SearchPage searchPage;
    AddToCartPage addToCartPage;
    LoginPage loginPage;


    //Configuring the Properties Files Here
    String configFileName;
    String currentWorkingDirectory;
    Properties configProperty;

    //Configuring the ReportFiles Here
    String reportFileName;
    ReportUtils reportUtils;


    // Calling the Properties Here
    @BeforeSuite
    public void preSetup() throws Exception {
        currentWorkingDirectory = System.getProperty("user.dir");
        configFileName = currentWorkingDirectory + "/config/config.properties";
        reportFileName = currentWorkingDirectory + "/Reports/TestReport.html";

        System.out.println("Config file path: " + configFileName);

        configProperty = ConfigUtils.readProperties(configFileName);

        // Debugging statement to check if configProperty is null
        if (configProperty == null) {
            throw new Exception("Failed to load config properties from " + configFileName);
        }


        //Calling ReportUtils here
        reportUtils = new ReportUtils(reportFileName);
    }


    @BeforeClass
    public void setUp() throws Exception {

        //Using the Url and Browser from the Property File
        url = configProperty.getProperty("url");
        String browser = configProperty.getProperty("browser");


        // Debugging statements to check the values of url and browser

        System.out.println("URL: " + url);
        System.out.println("Browser: " + browser);


        //Initializing the drivers here
        Cmmdriver = new CommonDriver(browser);
        driver = Cmmdriver.getDriver();
        searchPage = new SearchPage(driver);
        addToCartPage = new AddToCartPage(driver);
        loginPage = new LoginPage(driver);


        Cmmdriver.url(url);
    }

    //Tearing the Browser here
    @AfterClass
    public void tearDown() {
        Cmmdriver.closeAllBrowser();

    }

    @AfterSuite
    public void postTearDown() {
        reportUtils.flushReport();
    }
}
