package aqa_control_work.ui;

import aqa_control_work.business.NewAccountBO;
import aqa_control_work.data.NewAccountData;
import aqa_control_work.pages.NewAccountPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewAccountUITest {

    private WebDriver driver;
    private NewAccountPage newAccountPage;
    private NewAccountBO newAccountBO;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:8080/parabank/index.htm");

        newAccountPage = PageFactory.initElements(driver, NewAccountPage.class);
        newAccountBO = new NewAccountBO(driver, newAccountPage);
    }

    @Test
    public void fullNewAccountScenarioTest() {
        NewAccountData validData = new NewAccountData("john", "demo");
        newAccountBO.login(validData);

        boolean isAdded = newAccountBO.newAccount();
        Assert.assertTrue(isAdded);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
