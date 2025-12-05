package aqa_control_work.ui;

import aqa_control_work.business.LoginBO;
import aqa_control_work.data.LoginData;
import aqa_control_work.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class LoginUITest {

    private WebDriver driver;
    private LoginPage loginPage;
    private LoginBO loginBO;


    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:8080/parabank/index.htm");

        loginPage = PageFactory.initElements(driver, LoginPage.class);
        loginBO = new LoginBO(driver, loginPage);

    }

    @Test
    public void fullLoginScenarioTest() throws InterruptedException {

        LoginData invalidData = new LoginData("max", "code");
        loginBO.fale_login(invalidData);
        Assert.assertTrue(loginPage.getErrorMsg().isDisplayed());

        LoginData validData = new LoginData("john", "demo");
        loginBO.login(validData);
        Assert.assertTrue(loginPage.getLogoutBtn().isDisplayed());

        loginBO.logout();
        Assert.assertTrue(loginPage.getLoginBtn().isDisplayed());

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
