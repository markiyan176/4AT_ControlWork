package base;

import aqa_control_work.driver.DriverFactory;
import aqa_control_work.driver.DriverPool;
import aqa_control_work.utils.AllureListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

@Listeners(AllureListener.class)
public class BaseUITest {

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);
        DriverPool.setDriver(driver);
        DriverPool.getDriver().manage().window().maximize();
        DriverPool.getDriver().get("http://localhost:8080/parabank/index.htm");
    }

    @AfterMethod
    public void tearDown() {
        DriverPool.removeDriver();
    }
}