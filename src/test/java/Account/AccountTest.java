package Account;

import Base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import page.HomePage;

public class AccountTest extends BaseTest {

    @Test
    public void testAccount(){
//        WebDriver driver;
        HomePage homePage = new HomePage(driver);
        homePage.clickAccount();
    }
}
