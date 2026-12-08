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

public class CreateOrgwithIndustryAndType {
public static void main(String[] args) throws IOException, InterruptedException {
		
		JavaUtility jlib= new JavaUtility();
		FileUtility flib= new FileUtility();
		ExcelUtility elib= new ExcelUtility();
		WebDriverUtility wblib= new WebDriverUtility();
		
		String url=flib.getDataFromPropertiesfile("url");
		String username=flib.getDataFromPropertiesfile("username");
		String password=flib.getDataFromPropertiesfile("Password");
		
		int randomint=jlib.getRandomNumber();
		
		String OrgName = elib.getDataFromExcel("org",4,2)+randomint;
		String Industry =  elib.getDataFromExcel("org",4,3);
		String Type = elib.getDataFromExcel("org",4,4);
		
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
		cno.CreateOrg(OrgName); 
		wblib.selectByVisibleText(cno.getIndustry(),Industry);
		wblib.selectByVisibleText(cno.getType(),Type);
		cno.SaveButton();
		
		String IndName=oip.validationwithIndustry();
		
		 if(IndName.contains(Industry)) {
				System.out.println("Industry Added Sussessfully");
			}else {
				System.out.println("Industry not Added");
			}
			String TypeName=oip.validationwithtype();
		 if(TypeName.contains(Industry)) {
				System.out.println("TypeName Added Sussessfully");
			}else {
				System.out.println("TypeName not Added");
			}
		
		driver.quit();	
	}

}