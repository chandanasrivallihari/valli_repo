package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateOrganizationWithIndustriesTest {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		
		String Browser = flib.getDataFromPropertiesfile("browser");
		String URL = flib.getDataFromPropertiesfile("URL");
		String username = flib.getDataFromPropertiesfile("username");
		String Password = flib.getDataFromPropertiesfile("Password");
		
		// generate the random number
		

		// read test script data from excel file

		String orgname = elib.getDataFromExcel("org", 4, 2)+jlib.getRandomNumber();
		String industry= elib.getDataFromExcel("org", 4, 3);
		String type= elib.getDataFromExcel("org", 4, 4);

		WebDriver driver = null; // the intialization is taken in run time
		if (Browser.equals("Chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equals("Firefox")) {
			driver = new FirefoxDriver();
		} else if (Browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

//	  WebDriver driver = new FirefoxDriver(); // browser is hardcoded
//	FirefoxDriver driver = new FirefoxDriver();

		// step1: login to app
		wlib.waitForPageToLoad(driver);
		driver.get(URL); // url is hardcoded and next converted to data taken from property file

		driver.findElement(By.name("user_name")).sendKeys(username); // data is also hardcoded
		driver.findElement(By.name("user_password")).sendKeys(Password);
		driver.findElement(By.id("submitButton")).click();

		// step2 :navigation to organization module
		driver.findElement(By.linkText("Organizations")).click();

		// step3 : create a organization button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
        WebElement web= driver.findElement(By.name("industry"));
		
		wlib.selectByVisibleText(web, industry);
		
		 WebElement web1= driver.findElement(By.name("accounttype"));
			
		 wlib.selectByVisibleText(web1, type);

		// step-4 enter all the details in organization
		driver.findElement(By.name("accountname")).sendKeys(orgname);
//		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		
		// verify header msg expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerinfo.contains(orgname)) {
			System.out.println(orgname + "is created==pass");
		} else {
			System.out.println(orgname + "is not created==fail");
		}
		
		// verify header orgname info expected result

		String actorgname = driver.findElement(By.id("dtlview_Organization Name")).getText();
		if (actorgname.equals(orgname)) {
			System.out.println(orgname + "is created==pass");
		} else {
			System.out.println(orgname + "is not created==fail");
		}
		// step:5 log out
		Actions act = new Actions(driver);

		By userIcon = By.xpath("//img[contains(@src,'user.PNG')]");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement icon = wait.until(ExpectedConditions.visibilityOfElementLocated(userIcon));

		new Actions(driver).moveToElement(icon).perform();

//	 Thread.sleep(2000);

		By signOut = By.xpath("//a[contains(text(),'Sign Out')]");

		WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(signOut));

		logout.click();

		driver.quit();

	}

}
