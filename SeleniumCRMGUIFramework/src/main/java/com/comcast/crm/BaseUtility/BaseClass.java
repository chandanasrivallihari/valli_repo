
package com.comcast.crm.BaseUtility;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectRepositoryUtility.LoginPage;

public class BaseClass {

    protected WebDriver driver;

    DataBaseUtility dlib = new DataBaseUtility();
    FileUtility flib = new FileUtility();
    WebDriverUtility wlib = new WebDriverUtility();

    @BeforeSuite(alwaysRun = true)
    public void ConfigBS() throws SQLException {
        System.out.println("====== Connect to Database ======");
    }

    @BeforeClass(alwaysRun = true)
    public void ConfigBC() throws IOException {

        System.out.println("====== Before Class Started ======");

        String BROWSER = flib.getDataFromPropertiesfile("browser");

        if (BROWSER.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (BROWSER.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (BROWSER.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Invalid browser: " + BROWSER);
        }

        driver.manage().window().maximize();

        System.out.println("Browser Launched Successfully");
    }

    @BeforeMethod(alwaysRun = true)
    public void ConfigBM() throws IOException {

        String url = flib.getDataFromPropertiesfile("url");
        String username = flib.getDataFromPropertiesfile("username");
        String password = flib.getDataFromPropertiesfile("Password");

        driver.get(url);
        wlib.waitForPageToLoad(driver);

        LoginPage lp = new LoginPage(driver);
        lp.LoginApp(username, password);

        System.out.println("=========== Login to Application ===========");
    }

    @AfterMethod(alwaysRun = true)
    public void ConfigAM() {
        System.out.println("=========== Test Method Completed ===========");
    }

    @AfterClass(alwaysRun = true)
    public void ConfigAC() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("=========== Close the Browser ===========");
    }

    @AfterSuite(alwaysRun = true)
    public void ConfigAS() throws SQLException {
        System.out.println("====== After Suite Executed ======");
    }
}
