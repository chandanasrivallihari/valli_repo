package com.crm.pom.contacts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectRepositoryUtility.ContactsInfoPage;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;

public class CreateContactWithOrg {
public static void main(String[] args) throws IOException, InterruptedException {
		
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wblib= new WebDriverUtility();
		
		String url=flib.getDataFromPropertiesfile("url");
		String username=flib.getDataFromPropertiesfile("username");
		String password=flib.getDataFromPropertiesfile("Password");
		
		String OrgName =  elib.getDataFromExcel("Contact",7, 2);
		
		//launch browser
		WebDriver driver= new ChromeDriver();		
		wblib.waitForPageToLoad(driver);
		
		//login to application
		driver.get(url);
				
		LoginPage lp= new LoginPage(driver);
		HomePage hp=new HomePage(driver);
		ContactsPage Cp= new ContactsPage(driver);
		CreatenewContacts cnc=new CreatenewContacts(driver);
		ContactsInfoPage cip= new ContactsInfoPage(driver);
				
		
		lp.LoginApp(username, password);
		hp.Contactclick();
		Cp.CreateContactsClick();
//		cnc.CreateContactWithOrg(ContactName); 
		wblib.switchToOnUrl(driver,"module=Accounts");
//		driver.findElement(By.xpath("//a[text()='"+OrgName+"']")).click();
		driver.findElement(By.linkText("Organizations")).click();
		wblib.switchToOnUrl(driver, "module=Contacts");
		cnc.SaveBtn();
		
		String Org_name=driver.findElement(By.linkText("Organizations")).getText();
		
		 if(Org_name.contains(OrgName)) {
				System.out.println("OrgName Added Sussessfully");
			}else {
				System.out.println("OrgName not Added");
			}
		
		driver.quit();	
	}

}