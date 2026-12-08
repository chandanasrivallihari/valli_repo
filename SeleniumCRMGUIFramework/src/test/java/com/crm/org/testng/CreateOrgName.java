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

public class CreateOrgName extends ParameterExecution{

    @Test (groups = {"Smoke", "Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.IretryAnalyzerImplementation.class)
    public void createOrgWithName() throws IOException {

        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();

        String OrgName = elib.getDataFromExcel("org", 1, 2) + jlib.getRandomNumber();

        WebDriver driver = UtilityClassObject.getDriver();
        HomePage hp = new HomePage(driver);
        OrgPage op = new OrgPage(driver);
        CreateNewOrgPage cno = new CreateNewOrgPage(driver);
        OrgInfoPage oip = new OrgInfoPage(driver);

        hp.Orgclick();
        op.CreateOrgClick();
        cno.CreateOrg(OrgName);

        cno.SaveButton();

        String name = oip.validationwithName();

        Assert.assertTrue(
            name.contains(OrgName),
            "Organization name is not matching"
        );

        System.out.println("Organization created successfully");
    }
}
