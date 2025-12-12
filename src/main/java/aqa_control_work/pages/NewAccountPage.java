package aqa_control_work.pages;

import aqa_control_work.core.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NewAccountPage {

    private WebDriver driver;

    public NewAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new CustomFieldDecorator(new DefaultElementLocatorFactory(driver)), this);
    }

    @FindBy(xpath = "//input[@class='input' and @name='username']")
    private TextInput username;

    @FindBy(xpath = "//input[@class='input' and @name='password']")
    private TextInput password;

    @FindBy(xpath = "//input[@class='button' and @value='Log In']")
    private Button loginBtn;

    @FindBy(xpath = "//a[@href='openaccount.htm']")
    private Button openNewAccountBtn;

    @FindBy(xpath = "//input[@value='Open New Account']")
    private Button openNewAccountAcceptBtn;

    @FindBy(xpath = "//a[@id='newAccountId']")
    private Label bill;

    @FindBy(xpath = "//a[@href='overview.htm']")
    private Button accountsOverviewBtn;

    public Label getBillByNumber(String billNumber) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tbody//a[text()='" + billNumber + "']")
        ));
        return new Label(element);
    }

    public TextInput getUsername() { return username; }
    public TextInput getPassword() { return password; }
    public Button getLoginBtn() { return loginBtn; }
    public Button getOpenNewAccountBtn() { return openNewAccountBtn; }
    public Button getOpenNewAccountAcceptBtn() { return openNewAccountAcceptBtn; }
    public Label getBill() { return bill; }
    public Button getAccountsOverviewBtn() { return accountsOverviewBtn; }
}