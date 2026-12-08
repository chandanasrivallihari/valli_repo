package com.crm.pom.contacts;

import java.io.IOException;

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

public class CreateContactWithSupportDate {
public static void main(String[] args) throws IOException, InterruptedException {
		
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wblib= new WebDriverUtility();
		
		String url=flib.getDataFromPropertiesfile("url");
		String username=flib.getDataFromPropertiesfile("username");
		String password=flib.getDataFromPropertiesfile("Password");
		String ContactName =elib.getDataFromExcel("Contact",7, 2);
		String OrgName =  elib.getDataFromExcel("Contact",7, 3);
		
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
		String AddDate= jlib.getSystemDateYYDDMM();
		String dataReq=jlib.getReqDateYYYYMMDD(30);
		cnc.CreateOrgwithdate(ContactName, AddDate, dataReq); 
		cnc.SaveBtn();
		
		String Suppdate=cip.validateSupportdate();
		
		 if(Suppdate.contains(AddDate)) {
				System.out.println("Suppdate Added Sussessfully");
			}else {
				System.out.println("Suppdate not Added");
			}
		
		driver.quit();	
	}

}
