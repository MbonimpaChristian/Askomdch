package SearchPage;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.HomePage;
import page.SearchResultsPage;
import page.Store;
public class SearchTest extends BaseTest {
    @Test
    public void testSearchProduct() {

        HomePage homePage = new HomePage(driver);
        Store storePage = homePage.clickStore();

        SearchResultsPage resultsPage = storePage.searchProduct("anchor");

        Assert.assertTrue(
                resultsPage.getHeadingText().toLowerCase().contains("anchor"),
                "Search results not displayed correctly"
        );
    }
}

