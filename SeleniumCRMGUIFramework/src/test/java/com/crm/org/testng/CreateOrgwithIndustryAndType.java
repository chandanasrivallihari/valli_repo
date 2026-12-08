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
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectRepositoryUtility.CreateNewOrgPage;
import com.comcast.crm.objectRepositoryUtility.HomePage;
import com.comcast.crm.objectRepositoryUtility.OrgInfoPage;
import com.comcast.crm.objectRepositoryUtility.OrgPage;

public class CreateOrgwithIndustryAndType extends ParameterExecution {

    @Test(groups = {"Sanity", "Regression"},retryAnalyzer = com.crm.listenersUtility.IretryAnalyzerImplementation.class)
    public void createOrgWithIndustryAndType() throws IOException {

        JavaUtility jlib = new JavaUtility();
        ExcelUtility elib = new ExcelUtility();
        WebDriverUtility wblib = new WebDriverUtility();

        int randomint = jlib.getRandomNumber();

        String OrgName = elib.getDataFromExcel("org", 4, 2) + randomint;
        String Industry = elib.getDataFromExcel("org", 4, 3);
        String Type = elib.getDataFromExcel("org", 4, 4);

        WebDriver driver = UtilityClassObject.getDriver();
        HomePage hp = new HomePage(driver);
        OrgPage op = new OrgPage(driver);
        CreateNewOrgPage cno = new CreateNewOrgPage(driver);
        OrgInfoPage oip = new OrgInfoPage(driver);

        hp.Orgclick();
        op.CreateOrgClick();
        cno.CreateOrg(OrgName);

        wblib.selectByVisibleText(cno.getIndustry(), Industry);
        wblib.selectByVisibleText(cno.getType(), Type);

        cno.SaveButton();

        String IndName = oip.validationwithIndustry();
        Assert.assertTrue(IndName.contains(Industry));

        String TypeName = oip.validationwithtype();
        Assert.assertTrue(TypeName.contains(Type));

        System.out.println("Organization created with Industry and Type");
    }
}