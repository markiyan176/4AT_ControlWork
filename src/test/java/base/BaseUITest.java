package base;

import aqa_control_work.driver.DriverFactory;
import aqa_control_work.driver.DriverPool;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import java.time.Duration;

public class BaseUITest {

    private static final long IMPLICIT_WAIT_TIME = 10;

    @BeforeMethod
    @Parameters("browser")
    public void setup(String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_TIME));

        DriverPool.setDriver(driver);
    }

    @AfterMethod
    public void teardown() {
        DriverPool.removeDriver();
    }
}