package aqa_control_work.ui;

import aqa_control_work.business.TransferBO;
import aqa_control_work.data.TransferData;
import aqa_control_work.driver.DriverPool;
import aqa_control_work.pages.TransferPage;
import base.BaseUITest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TransferUITest extends BaseUITest {

    private TransferPage transferPage;
    private TransferBO transferBO;

    @BeforeMethod
    public void initPageObjects() {
        transferPage = new TransferPage(DriverPool.getDriver());
        transferBO = new TransferBO(transferPage);
    }

    @Test
    public void fullTransferScenarioTest() throws InterruptedException {
        TransferData validData = new TransferData("john", "demo", "100");
        transferBO.login(validData);
        boolean result = transferBO.processTransferAndVerify(validData);
        Assert.assertTrue(result);
    }
}