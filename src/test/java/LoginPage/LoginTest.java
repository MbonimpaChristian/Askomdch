package LoginPage;

import Base.BaseTest;
import org.testng.annotations.Test;
import page.HomePage;
import page.LoginPage;
import page.RegisterPage;
import page.SecureAreaPage;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void testSuccessfulLogin(){

        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = homePage.clickAccount();
        RegisterPage registerPage = new RegisterPage(driver);

        loginPage.setUsername("Maleek");
        loginPage.setPassword("Password");
        SecureAreaPage secureAreaPage = loginPage.clickLoginButton();

//        assertTrue(
//                secureAreaPage.getAlertText().contains("Hello"),
//                "Login was not successful"
//        );
    }
}
