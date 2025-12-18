package DropDown;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.CategoryPage;
import page.Store;

import static org.testng.Assert.assertTrue;

public class BrowserCategoryTest extends BaseTest {
    @Test
    public void testBrowserByCategory(){

       var storePage= homePage.clickStore();
       var categoryPage = storePage.selectCategory("women");
       String actualResult = categoryPage.getCategoryTitle();
       String expectedResult = "Women";
       assertTrue(actualResult.contains(expectedResult),"something went wrong");


//        Assert.assertTrue(
//                categorypage.getCategoryTitle().contains("Men"),
//                "Category page title does not match");
    }
}
