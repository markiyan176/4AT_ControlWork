package aqa_control_work.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TransferPage {

    @FindBy(xpath = "//input[@class='input' and @name='username']")
    private WebElement username;

    @FindBy(xpath = "//input[@class='input' and @name='password']")
    private WebElement password;

    @FindBy(xpath = "//input[@class='button' and @value='Log In']")
    private WebElement loginBtn;

    @FindBy(xpath = "//a[@href=\"overview.htm\"]")
    private WebElement accountsOverviewBtn;

    @FindBy(xpath = "//tbody/tr[1]/td[1]/a")
    private WebElement firstNumber;

    @FindBy(xpath = "//tbody/tr[1]/td[2]")
    private WebElement firstBill;

    @FindBy(xpath = "//tbody/tr[2]/td[1]/a")
    private WebElement secondNumber;

    @FindBy(xpath = "//tbody/tr[2]/td[2]")
    private WebElement secondBill;

    @FindBy(xpath = "//a[@href='transfer.htm']")
    private WebElement transferFundsBtn;

    @FindBy(xpath = "//input[@id='amount']")
    private WebElement amount;

    @FindBy(xpath = "//select[@id='fromAccountId']")
    private WebElement fromAccount;

    @FindBy(xpath = "//select[@id='toAccountId']")
    private WebElement toAccount;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement transferBtn;

    @FindBy(xpath = "//div[@id='showResult']/p[1]")
    private WebElement complete;



    public WebElement getUsername() { return username; }
    public WebElement getPassword() { return password; }
    public WebElement getLoginBtn() { return loginBtn; }
    public WebElement getAccountsOverviewBtn() { return accountsOverviewBtn; }
    public WebElement getfirstNumber() { return firstNumber; }
    public WebElement getfirstBill() { return firstBill; }
    public WebElement getsecondNumber() { return secondNumber; }
    public WebElement getsecondBill() { return secondBill; }
    public WebElement getTransferFunds() { return transferFundsBtn; }
    public WebElement getAmount() { return amount; }
    public WebElement getFromAccount() { return fromAccount; }
    public WebElement getToAccount() { return toAccount; }
    public WebElement getTransfer() { return transferBtn; }
    public WebElement getComplete() { return complete; }
}
