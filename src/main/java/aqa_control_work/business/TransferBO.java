package aqa_control_work.business;

import aqa_control_work.data.TransferData;
import aqa_control_work.driver.DriverPool;
import aqa_control_work.pages.TransferPage;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransferBO {

    private TransferPage transferPage;
    private WebDriverWait wait;

    public TransferBO(TransferPage transferPage) {
        this.transferPage = transferPage;
        this.wait = new WebDriverWait(DriverPool.getDriver(), Duration.ofSeconds(10));
    }

    @Step("Login for transfer")
    public void login(TransferData data) {
        transferPage.getUsername().type(data.getUsername());
        transferPage.getPassword().type(data.getPassword());
        transferPage.getLoginBtn().click();
    }

    @Step("Process transfer and verify balance")
    public boolean processTransferAndVerify(TransferData data) {
        transferPage.getAccountsOverviewBtn().click();
        
        String firstAccountNum = transferPage.getfirstNumber().getText().trim();
        double initialFirstBill = transferPage.getfirstBill().getNumericText();

        String secondAccountNum = transferPage.getsecondNumber().getText().trim();
        double initialSecondBill = transferPage.getsecondBill().getNumericText();

        transferPage.getTransferFunds().click();
        transferPage.getAmount().type(data.getValue());

        double transferAmount = Double.parseDouble(data.getValue());

        transferPage.getFromAccount().selectByVisibleText(firstAccountNum);
        transferPage.getToAccount().selectByVisibleText(secondAccountNum);

        transferPage.getTransfer().click();

        transferPage.getAccountsOverviewBtn().click();


        double finalFirstBill = transferPage.getfirstBill().getNumericText();
        double finalSecondBill = transferPage.getsecondBill().getNumericText();

        boolean isDebitCorrect = Math.abs(finalFirstBill - (initialFirstBill - transferAmount)) < 0.01;
        boolean isCreditCorrect = Math.abs(finalSecondBill - (initialSecondBill + transferAmount)) < 0.01;

        return isDebitCorrect && isCreditCorrect;
    }
}