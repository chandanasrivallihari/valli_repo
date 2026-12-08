package com.crm.org.testng;



import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.BaseUtility.BaseClass;
import com.comcast.crm.BaseUtility.ParameterExecution;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;

public class CreateOrgWithPhoneNo extends ParameterExecution {

    @Test (groups= {"Sanity","Regression"},retryAnalyzer = com.crm.listenersUtility.IretryAnalyzerImplementation.class)
    public void createOrgWithPhoneNo() throws IOException {

        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();

        int randomint = jlib.getRandomNumber();

        String OrgName = elib.getDataFromExcel("org", 7, 2) + randomint;
        String PhNo = elib.getDataFromExcel("org", 7, 3);

        WebDriver driver = UtilityClassObject.getDriver();

        HomePage hp = new HomePage(driver);
        OrgPage op = new OrgPage(driver);
        CreateNewOrgPage cno = new CreateNewOrgPage(driver);
        OrgInfoPage oip = new OrgInfoPage(driver);

        hp.Orgclick();
        op.CreateOrgClick();
        cno.CreateOrg(OrgName, PhNo);

        cno.SaveButton();

        String Phone = oip.validationwithPhone();

        Assert.assertTrue(Phone.contains(PhNo));

        System.out.println("Organization created with Phone Number");
    }
}
