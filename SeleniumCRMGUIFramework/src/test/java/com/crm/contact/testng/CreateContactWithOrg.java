package com.crm.contact.testng;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.BaseUtility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;

public class CreateContactWithOrg extends ParameterExecution {

    @Test (groups= {"Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.IretryAnalyzerImplementation.class)
    public void createContactWithOrg() throws IOException {

        ExcelUtility elib = new ExcelUtility();
        WebDriverUtility wblib = new WebDriverUtility();

        String ContactName = elib.getDataFromExcel("contact", 7, 2);
        String OrgName = elib.getDataFromExcel("contact", 7, 3);

        WebDriver driver = UtilityClassObject.getDriver();
        HomePage hp = new HomePage(driver);
        ContactsPage cp = new ContactsPage(driver);
        CreatenewContacts cnc = new CreatenewContacts(driver);

        hp.Contactclick();
        cp.CreateContactsClick();

        cnc.CreateContactWithOrg(ContactName);
        wblib.switchToOnUrl(driver, "module=Accounts");
        driver.findElement(By.xpath("//a[text()='" + OrgName + "']")).click();
        wblib.switchToOnUrl(driver, "module=Contacts");
        cnc.SaveBtn();

        String org_name = driver.findElement(By.xpath("//a[text()='" + OrgName + "']")).getText();

        Assert.assertTrue(org_name.contains(OrgName));

        System.out.println("Contact created with Organization");
    }
}