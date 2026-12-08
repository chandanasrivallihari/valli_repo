package com.crm.contact.testng;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.BaseUtility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectRepositoryUtility.ContactsInfoPage;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;

public class CreateContactwithLastname extends ParameterExecution {

    @Test (groups= {"Smoke", "Sanity", "Regression"}, retryAnalyzer = com.crm.listenersUtility.IretryAnalyzerImplementation.class)
    public void createContactWithName() throws IOException {

        ExcelUtility elib = new ExcelUtility();

        String ContactName = elib.getDataFromExcel("contact", 1, 2);

       WebDriver driver = UtilityClassObject.getDriver();
        HomePage hp = new HomePage(driver);
        ContactsPage cp = new ContactsPage(driver);
        CreatenewContacts cnc = new CreatenewContacts(driver);
        ContactsInfoPage cip = new ContactsInfoPage(driver);

        hp.Contactclick();
        cp.CreateContactsClick();
        cnc.CreateContact(ContactName);
        cnc.SaveBtn();

        String name = cip.ValidateWithName();

        Assert.assertTrue(name.contains(ContactName));

        System.out.println("Contact created successfully");
    }
}