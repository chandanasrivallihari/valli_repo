package com.crm.contact.testng;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.BaseUtility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectRepositoryUtility.ContactsInfoPage;
import com.comcast.crm.objectRepositoryUtility.ContactsPage;
import com.comcast.crm.objectRepositoryUtility.CreatenewContacts;
import com.comcast.crm.objectRepositoryUtility.HomePage;

public class CreateContactWithSupportDate extends ParameterExecution {

    @Test (groups= {"Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.IretryAnalyzerImplementation.class)
    public void createContactWithSupportDate() throws IOException {

        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();

        String ContactName = elib.getDataFromExcel("contact", 4, 2);

        WebDriver driver = UtilityClassObject.getDriver();
        HomePage hp = new HomePage(driver);
        ContactsPage cp = new ContactsPage(driver);
        CreatenewContacts cnc = new CreatenewContacts(driver);
        ContactsInfoPage cip = new ContactsInfoPage(driver);

        hp.Contactclick();
        cp.CreateContactsClick();

        String AddDate = jlib.getSystemDateYYDDMM();
        String dataReq = jlib.getReqDateYYYYMMDD(30);

        cnc.CreateOrgwithdate(ContactName, AddDate, dataReq);
        cnc.SaveBtn();

        String Suppdate = cip.validateSupportdate();

        Assert.assertTrue(Suppdate.contains(AddDate));

        System.out.println("Contact created with Support Start Date");
    }
}