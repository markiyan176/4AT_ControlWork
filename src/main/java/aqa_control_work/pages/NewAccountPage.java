package aqa_control_work.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NewAccountPage {

    private WebDriver driver;

    public NewAccountPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//input[@class='input' and @name='username']")
    private WebElement username;

    @FindBy(xpath = "//input[@class='input' and @name='password']")
    private WebElement password;

    @FindBy(xpath = "//input[@class='button' and @value='Log In']")
    private WebElement loginBtn;

    @FindBy(xpath = "//a[@href='openaccount.htm']")
    private WebElement openNewAccountBtn;

    @FindBy(xpath = "//input[@value='Open New Account']")
    private WebElement openNewAccountAcceptBtn;

    @FindBy(xpath = "//a[@id='newAccountId']")
    private WebElement bill;

    @FindBy(xpath = "//a[@href='overview.htm']")
    private WebElement accountsOverviewBtn;

    public WebElement getBillByNumber(String billNumber) {
        return driver.findElement(By.xpath("//tbody//a[text()='" + billNumber + "']"));
    }

    public WebElement getUsername() { return username; }
    public WebElement getPassword() { return password; }
    public WebElement getLoginBtn() { return loginBtn; }
    public WebElement getOpenNewAccountBtn() { return openNewAccountBtn; }
    public WebElement getOpenNewAccountAcceptBtn() { return openNewAccountAcceptBtn; }
    public WebElement getBill() { return bill; }
    public WebElement getAccountsOverviewBtn() { return accountsOverviewBtn; }
}