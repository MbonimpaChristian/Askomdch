package Store;

import Base.BaseTest;
import org.testng.annotations.Test;
import page.HomePage;

public class StoreTest extends BaseTest {
    @Test
    public void testStore(){
        HomePage homePage = new HomePage(driver);
        homePage.clickStore();
    }
}
