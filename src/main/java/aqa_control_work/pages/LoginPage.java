package aqa_control_work.pages;

import aqa_control_work.core.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;

public class LoginPage {

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(new CustomFieldDecorator(new DefaultElementLocatorFactory(driver)), this);
    }

    @FindBy(xpath = "//input[@class='input' and @name='username']")
    private TextInput username;

    @FindBy(xpath = "//input[@class='input' and @name='password']")
    private TextInput password;

    @FindBy(xpath = "//input[@class='button' and @value='Log In']")
    private Button loginBtn;

    @FindBy(xpath = "//a[@href=\"logout.htm\"]")
    private Button logoutBtn;

    @FindBy(xpath = "//p[@class=\"error\"]")
    private Label errorMsg;

    public TextInput getUsername() { return username; } // Було WebElement, стало TextInput
    public TextInput getPassword() { return password; } // Було WebElement, стало TextInput
    public Button getLoginBtn() { return loginBtn; }
    public Button getLogoutBtn() { return logoutBtn; }
    public Label getErrorMsg() { return errorMsg; }
}