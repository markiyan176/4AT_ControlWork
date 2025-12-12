package aqa_control_work.ui;

import aqa_control_work.business.LoginBO;
import aqa_control_work.data.LoginData;
import aqa_control_work.driver.DriverPool;
import aqa_control_work.pages.LoginPage;
import base.BaseUITest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginUITest extends BaseUITest {

    private LoginPage loginPage;
    private LoginBO loginBO;

    @BeforeMethod
    public void initPageObjects() {
        loginPage = new LoginPage(DriverPool.getDriver());
        loginBO = new LoginBO(loginPage);
    }

    @Test
    public void fullLoginScenarioTest() {
        LoginData invalidData = new LoginData("max", "code");
        loginBO.fale_login(invalidData);
        Assert.assertTrue(loginPage.getErrorMsg().isDisplayed());

        LoginData validData = new LoginData("john", "demo");
        loginBO.login(validData);
        Assert.assertTrue(loginPage.getLogoutBtn().isDisplayed());

        loginBO.logout();
        Assert.assertTrue(loginPage.getLoginBtn().isDisplayed());
    }
}