package Hover;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.HomePage;
import page.MiniCartPage;

public class HoverMiniCartTest extends BaseTest {
    @Test
    public void testMiniCartOnHover() {

        HomePage homePage = new HomePage(driver);

        homePage.hover();

        MiniCartPage miniCartPage = new MiniCartPage(driver);

        Assert.assertTrue(
                miniCartPage.isMiniCartVisible(),
                "No products in the cart."
        );

//        Assert.assertTrue(
//                miniCartPage.getNumberOfItems() > 0,
//                "Mini cart is visible but empty"
//        );
    }
}
