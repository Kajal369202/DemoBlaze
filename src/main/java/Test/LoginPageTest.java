   package Test;

import org.testng.annotations.Test;

import Base.BaseClass;

import Page.LoginPage;

public class LoginPageTest
        extends BaseClass {

    @Test
    public void loginTest()
            throws Exception {

        // Create LoginPage Object
        LoginPage lp =
                new LoginPage(driver);

        // Login Values
        String username =
                "kajalkaju";

        String password =
                "hridhu12345678";

        // Login
        lp.login(username, password);
    }
}