package aqa_control_work.business;

import aqa_control_work.data.LoginData;
import aqa_control_work.driver.DriverPool;
import aqa_control_work.pages.LoginPage;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginBO {

    private LoginPage loginPage;
    private WebDriverWait wait;

    public LoginBO(LoginPage loginPage) {
        this.loginPage = loginPage;
        this.wait = new WebDriverWait(DriverPool.getDriver(), Duration.ofSeconds(5));
    }

    @Step("Failed login attempt with username: {data.username}")
    public void fale_login(LoginData data) {
        loginPage.getUsername().type(data.getUsername());
        loginPage.getPassword().type(data.getPassword());
        loginPage.getLoginBtn().click();

        wait.until(ExpectedConditions.visibilityOf(loginPage.getErrorMsg()));
    }

    @Step("Successful login with username: {data.username}")
    public void login(LoginData data) {
        loginPage.getUsername().type(data.getUsername());
        loginPage.getPassword().type(data.getPassword());
        loginPage.getLoginBtn().click();

        wait.until(ExpectedConditions.visibilityOf(loginPage.getLogoutBtn()));
    }

    @Step("Logout")
    public void logout() {
        loginPage.getLogoutBtn().click();
        wait.until(ExpectedConditions.visibilityOf(loginPage.getLoginBtn()));
    }
}