package aqa_control_work.business;

import aqa_control_work.data.LoginData;
import aqa_control_work.pages.LoginPage;
import aqa_control_work.core.WebElementWrapper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginBO {
    //todo
    // 1. Verify invalid login
    // 2. Verify user is loged in
    // 3. Verify logout

    private WebDriver driver;
    private LoginPage loginPage;
    private WebElementWrapper elementWrapper;
    private WebDriverWait wait;

    public LoginBO(WebDriver driver, LoginPage loginPage) {
        this.driver = driver;
        this.loginPage = loginPage;
        this.elementWrapper = new WebElementWrapper(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void fale_login(LoginData data) {
        elementWrapper.type(loginPage.getUsername(), data.getUsername());
        elementWrapper.type(loginPage.getPassword(), data.getPassword());
        elementWrapper.click(loginPage.getLoginBtn());
        wait.until(ExpectedConditions.visibilityOf(loginPage.getErrorMsg()));
    }

    public void login(LoginData data) {
        elementWrapper.type(loginPage.getUsername(), data.getUsername());
        elementWrapper.type(loginPage.getPassword(), data.getPassword());
        elementWrapper.click(loginPage.getLoginBtn());
        wait.until(ExpectedConditions.visibilityOf(loginPage.getLogoutBtn()));
    }
    public void logout() {
        elementWrapper.click(loginPage.getLogoutBtn());
        wait.until(ExpectedConditions.visibilityOf(loginPage.getLoginBtn()));
    }
}
