package aqa_control_work.pages;

import aqa_control_work.core.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

public class TransferPage {

    public TransferPage(WebDriver driver) {
        PageFactory.initElements(new CustomFieldDecorator(new DefaultElementLocatorFactory(driver)), this);
    }

    @FindBy(xpath = "//input[@class='input' and @name='username']")
    private TextInput username;

    @FindBy(xpath = "//input[@class='input' and @name='password']")
    private TextInput password;

    @FindBy(xpath = "//input[@class='button' and @value='Log In']")
    private Button loginBtn;

    @FindBy(xpath = "//a[@href=\"overview.htm\"]")
    private Button accountsOverviewBtn;

    @FindBy(xpath = "//tbody/tr[1]/td[1]/a")
    private Label firstNumber;

    @FindBy(xpath = "//tbody/tr[1]/td[2]")
    private Label firstBill;

    @FindBy(xpath = "//tbody/tr[2]/td[1]/a")
    private Label secondNumber;

    @FindBy(xpath = "//tbody/tr[2]/td[2]")
    private Label secondBill;

    @FindBy(xpath = "//a[@href='transfer.htm']")
    private Button transferFundsBtn;

    @FindBy(xpath = "//input[@id='amount']")
    private TextInput amount;

    @FindBy(xpath = "//select[@id='fromAccountId']")
    private Selector fromAccount;

    @FindBy(xpath = "//select[@id='toAccountId']")
    private Selector toAccount;

    @FindBy(xpath = "//input[@type='submit']")
    private Button transferBtn;

    @FindBy(xpath = "//div[@id='showResult']/p[1]")
    private Label complete;

    public TextInput getUsername() { return username; }
    public TextInput getPassword() { return password; }
    public Button getLoginBtn() { return loginBtn; }
    public Button getAccountsOverviewBtn() { return accountsOverviewBtn; }
    public Label getfirstNumber() { return firstNumber; }
    public Label getfirstBill() { return firstBill; }
    public Label getsecondNumber() { return secondNumber; }
    public Label getsecondBill() { return secondBill; }
    public Button getTransferFunds() { return transferFundsBtn; }

    public TextInput getAmount() { return amount; } // TextInput!

    public Selector getFromAccount() { return fromAccount; } // Selector!
    public Selector getToAccount() { return toAccount; }     // Selector!

    public Button getTransfer() { return transferBtn; }
    public Label getComplete() { return complete; }
}