package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactWithOrgTest {

	public static void main(String[] args) throws IOException {
		//create a object
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();
		
		String Browser = flib.getDataFromPropertiesfile("browser");
		String URL = flib.getDataFromPropertiesfile("url");
		String username = flib.getDataFromPropertiesfile("username");
		String Password = flib.getDataFromPropertiesfile("Password");

		// generate the random number
		Random random = new Random();
		int randomInt = random.nextInt(1000);

		System.out.println(randomInt);

		// read test script data from excel file

		String orgname = elib.getDataFromExcel("contact", 7, 2)+jlib.getRandomNumber();
		String contactLastName= elib.getDataFromExcel("contact", 4, 2);
		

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

//		  WebDriver driver = new FirefoxDriver(); // browser is hardcoded
//		FirefoxDriver driver = new FirefoxDriver();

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

		// step-4 enter all the details in organization
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		// verify header msg expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerinfo.contains(orgname)) {
			System.out.println(orgname + "is created==pass");
		} else {
			System.out.println(orgname + "is not created==fail");
		}

		// step=5 //navigate to organization module
		driver.findElement(By.linkText("Contacts")).click();

		// step=6 //click on create organization button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();

		// step=7 //enter all the details of org
		driver.findElement(By.name("lastname")).sendKeys(contactLastName);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();

		// switch to child window
		wlib.switchToOnUrl(driver, "module =Accounts");

		
		driver.findElement(By.name("search_text")).sendKeys(orgname);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
	
		//switch to parent window
		Set<String> set1 = driver.getWindowHandles();
		Iterator<String> it1 = set1.iterator();

		while (it1.hasNext()) {
			String windowID = it1.next();
			driver.switchTo().window(windowID);

			String actUrl = driver.getCurrentUrl();
			if (actUrl.contains("Contacts&action")) {
				break;
			}

	}
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//		 headerinfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerinfo.contains(contactLastName)) {
			System.out.println(orgname + "is created==pass");
		}
		else {
			System.out.println(orgname + "is not created==fail");
		}
		//verify header orgname info expected result
		String actorgname= driver.findElement(By.id("mouseArea_Organization Name")).getText();
		System.out.println(actorgname);
		if(actorgname.trim().equals(orgname)) {
			System.out.println(orgname + "info is created =pass");
			
		}else {
			System.out.println(orgname + "info is not created = pass");
		}
   driver.quit();
}
}
