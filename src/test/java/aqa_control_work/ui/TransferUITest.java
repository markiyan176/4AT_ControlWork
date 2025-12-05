package aqa_control_work.ui;


import aqa_control_work.business.TransferBO;
import aqa_control_work.data.TransferData;
import aqa_control_work.pages.TransferPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TransferUITest {

    private WebDriver driver;
    private TransferPage transferPage;
    private TransferBO transferBO;


    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://localhost:8080/parabank/index.htm");

        transferPage = PageFactory.initElements(driver, TransferPage.class);
        transferBO = new TransferBO(driver, transferPage);

    }

    @Test
    public void fullLoginScenarioTest() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        TransferData validData = new TransferData("john", "demo", "100");
        transferBO.login(validData);
        transferBO.processTransferAndVerify(validData);
        Assert.assertTrue(transferBO.processTransferAndVerify(validData),
                "Помилка! Баланси рахунків не оновилися коректно після переказу.");

    }


    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
