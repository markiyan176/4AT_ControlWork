package dataproviders;

import aqa_control_work.data.LoginData;
import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public static Object[][] createLoginData() {
        return new Object[][] {
                { new LoginData("john", "demo") },
                { new LoginData("invalid", "user") }
        };
    }
}