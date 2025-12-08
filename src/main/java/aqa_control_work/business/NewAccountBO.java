package aqa_control_work.business;

import aqa_control_work.core.WebElementWrapper;
import aqa_control_work.pages.NewAccountPage;
import aqa_control_work.data.NewAccountData;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewAccountBO {

    private WebDriver driver;
    private NewAccountPage newAccountPage;
    private WebElementWrapper elementWrapper;
    private WebDriverWait wait;

    private String bill;

    public NewAccountBO(WebDriver driver, NewAccountPage newAccountPage) {
        this.driver = driver;
        this.newAccountPage = newAccountPage;
        this.elementWrapper = new WebElementWrapper(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(NewAccountData data) {
        elementWrapper.type(newAccountPage.getUsername(), data.getUsername());
        elementWrapper.type(newAccountPage.getPassword(), data.getPassword());
        elementWrapper.click(newAccountPage.getLoginBtn());
    }

    public boolean newAccount() {
        elementWrapper.click(newAccountPage.getOpenNewAccountBtn());


        wait.until(ExpectedConditions.visibilityOf(newAccountPage.getOpenNewAccountAcceptBtn()));
        elementWrapper.click(newAccountPage.getOpenNewAccountAcceptBtn());

        WebElement checkBillElement = wait.until(
                ExpectedConditions.visibilityOf(newAccountPage.getBill())
        );

        this.bill = checkBillElement.getText().trim();
        elementWrapper.click(newAccountPage.getAccountsOverviewBtn());

        try {
            wait.until(d -> newAccountPage.getBillByNumber(this.bill).isDisplayed());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}