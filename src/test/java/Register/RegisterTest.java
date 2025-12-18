package Register;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.HomePage;
import page.RegisterPage;

public class RegisterTest extends BaseTest {
    @Test
    public void testSuccessRegistration(){
        HomePage homePage = new HomePage(driver);
        homePage.clickAccount();

        RegisterPage registerPage = new RegisterPage(driver);

        String username = "Malek" + System.currentTimeMillis();
        String email ="Malek" + System.currentTimeMillis() + "@gmail.com";
        String password ="Malek@1234";

        registerPage.enterUsername(username);
        registerPage.enterEmail(email);
        registerPage.enterPassword(password);
        registerPage.clickRegister();

        String pageText = registerPage.getSuccessText();
        Assert.assertTrue(pageText.contains("Hello"),"Registration may have failed. Actual text: " +pageText);
    }

}
