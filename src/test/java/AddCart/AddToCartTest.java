package AddCart;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.ProductPage;
import page.Store;

public class AddToCartTest extends BaseTest{

    @Test
    public void testAddProductToCart() {
        Store store = new Store(driver);

        store.openProductByIndex(0);

        ProductPage product = new ProductPage(driver);
        String productTitle = product.getProductTitle();
        product.addToCart();
        String message = product.getSuccessMessage();
        Assert.assertTrue(message.contains(productTitle), "Product not added to cart successfully!");
    }

}
