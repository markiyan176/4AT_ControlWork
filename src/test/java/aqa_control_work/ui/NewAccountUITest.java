package aqa_control_work.ui;

import aqa_control_work.business.NewAccountBO;
import aqa_control_work.data.NewAccountData;
import aqa_control_work.driver.DriverPool;
import aqa_control_work.pages.NewAccountPage;
import base.BaseUITest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewAccountUITest extends BaseUITest {

    private NewAccountPage newAccountPage;
    private NewAccountBO newAccountBO;

    @BeforeMethod
    public void initPageObjects() {
        newAccountPage = new NewAccountPage(DriverPool.getDriver());
        newAccountBO = new NewAccountBO(newAccountPage);
    }

    @Test
    public void fullNewAccountScenarioTest() {
        NewAccountData validData = new NewAccountData("john", "demo");
        newAccountBO.login(validData);

        boolean isAdded = newAccountBO.newAccount();
        Assert.assertTrue(isAdded);
    }
}