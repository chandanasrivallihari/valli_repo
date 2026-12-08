package com.crm.pom.organisation;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.LoginPage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;

public class CreateOrgwithPhoneNo {
	public static void main(String[] args) throws IOException {
		
	
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wblib= new WebDriverUtility();
		
		String url=flib.getDataFromPropertiesfile("url");
		String username=flib.getDataFromPropertiesfile("username");
		String password=flib.getDataFromPropertiesfile("Password");
		
		int randomint=jlib.getRandomNumber();
		
		String OrgName = elib.getDataFromExcel("org",7,2)+ randomint;
		String PhNo = elib.getDataFromExcel("org",7,3);
				
		//launch browser
		WebDriver driver= new ChromeDriver();		
		wblib.waitForPageToLoad(driver);
		
		//login to application
		driver.get(url);
				
		LoginPage lp= new LoginPage(driver);
		HomePage hp=new HomePage(driver);
		OrgPage Op= new OrgPage(driver);
		CreateNewOrgPage cno=new CreateNewOrgPage(driver);
		OrgInfoPage oip= new OrgInfoPage(driver);
				
		
		lp.LoginApp(username, password);
		hp.Orgclick();
		Op.CreateOrgClick();
		cno.CreateOrg(OrgName,PhNo); 
		cno.SaveButton();
		
		String Phone=oip.validationwithPhone();
		
		 if(Phone.contains(PhNo)) {
				System.out.println("Phno Added Sussessfully");
			}else {
				System.out.println("Phno not Added");
			}
		
		driver.quit();	
	}
		
		
	}