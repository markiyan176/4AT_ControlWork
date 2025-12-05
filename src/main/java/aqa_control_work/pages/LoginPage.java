package aqa_control_work.pages;
import aqa_control_work.business.TransferBO;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

    @FindBy(xpath = "//input[@class='input' and @name='username']")
    private WebElement username;

    @FindBy(xpath = "//input[@class='input' and @name='password']")
    private WebElement password;

    @FindBy(xpath = "//input[@class='button' and @value='Log In']")
    private WebElement loginBtn;

    @FindBy(xpath = "//a[@href=\"logout.htm\"]")
    private WebElement logoutBtn;

    @FindBy(xpath = "//p[@class=\"error\"]")
    private WebElement errorMsg;


    public WebElement getUsername() { return username; }
    public WebElement getPassword() { return password; }
    public WebElement getLoginBtn() { return loginBtn; }
    public WebElement getLogoutBtn() { return logoutBtn; }
    public WebElement getErrorMsg() { return errorMsg; }
}
