package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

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
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreateContactWithSupportDateTest {

	public static void main(String[] args) throws IOException {
		FileUtility flib = new FileUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		
		
		String Browser = flib.getDataFromPropertiesfile("browser");
		String URL = flib.getDataFromPropertiesfile("URL");
		String username = flib.getDataFromPropertiesfile("username");
		String Password = flib.getDataFromPropertiesfile("Password");
		// generate the random number
		Random random = new Random();
		int randomInt = random.nextInt(1000);

		System.out.println(randomInt);


		// read test script data from excel file

		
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

		// step1: login to app
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				driver.get(URL); // url is hardcoded and next converted to data taken from property file

				driver.findElement(By.name("user_name")).sendKeys(username); // data is also hardcoded
				driver.findElement(By.name("user_password")).sendKeys(Password);
				driver.findElement(By.id("submitButton")).click();
				
				// step2 :navigation to organization module
				driver.findElement(By.linkText("Contacts")).click();
				
				// step3 : create a organization button
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				
				
				// step4:enter all the details and create new Organization
				
			String startDate = jlib.getSystemDateYYDDMM();
			String endDate = jlib.getSystemDateYYDDMM();
					
				driver.findElement(By.name("lastname")).sendKeys(contactLastName);
				driver.findElement(By.name("support_start_date")).clear();
				driver.findElement(By.name("support_start_date")).sendKeys(startDate);
				
				driver.findElement(By.name("support_end_date")).clear();
				driver.findElement(By.name("support_end_date")).sendKeys(endDate);
				
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				// verify Header lastName info Expected Result
				String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
				if (actStartDate.equals(startDate)) {
					System.out.println(startDate + "information is verified==PASS");
				} else {
					System.out.println(startDate+ "information  is not verified==FAIL");
				}
           
				
				String actendDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
				if (actendDate.equals(endDate)) {
					System.out.println(endDate + "information is verified==PASS");
				} else {
					System.out.println(endDate + "information  is not verified==FAIL");
				}

				
				
				
		
				// step 5: logout
				Actions act = new Actions(driver);
				 
				By userIcon = By.xpath("//img[contains(@src,'user.PNG')]");

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				WebElement icon = wait.until(ExpectedConditions.visibilityOfElementLocated(userIcon));

				new Actions(driver).moveToElement(icon).perform();

//				 Thread.sleep(2000);

				By signOut = By.xpath("//a[contains(text(),'Sign Out')]");

				WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(signOut));

				logout.click();

				driver.quit();

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
