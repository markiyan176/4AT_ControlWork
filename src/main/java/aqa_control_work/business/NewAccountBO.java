package aqa_control_work.business;

import aqa_control_work.data.NewAccountData;
import aqa_control_work.driver.DriverPool;
import aqa_control_work.pages.NewAccountPage;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewAccountBO {

    private NewAccountPage newAccountPage;
    private WebDriverWait wait;
    private String bill;

    public NewAccountBO(NewAccountPage newAccountPage) {
        this.newAccountPage = newAccountPage;
        this.wait = new WebDriverWait(DriverPool.getDriver(), Duration.ofSeconds(10));
    }

    @Step("Login for new account creation")
    public void login(NewAccountData data) {
        newAccountPage.getUsername().type(data.getUsername());
        newAccountPage.getPassword().type(data.getPassword());
        newAccountPage.getLoginBtn().click();
    }

    @Step("Create new account and verify")
    public boolean newAccount() {
        newAccountPage.getOpenNewAccountBtn().click();

        newAccountPage.getOpenNewAccountAcceptBtn().click();

        // Label.getText() вже містить очікування видимості
        this.bill = newAccountPage.getBill().getText().trim();
        newAccountPage.getAccountsOverviewBtn().click();

        // Використовуємо isDisplayedSafely() з Label для перевірки
        return newAccountPage.getBillByNumber(this.bill).isDisplayedSafely();
    }
}