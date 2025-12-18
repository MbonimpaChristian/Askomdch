package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class SearchResultsPage {
    private WebDriver driver;

    private By productTitles = By.cssSelector(".product-title,woocommerce-products-header__title page-title");

    public SearchResultsPage(WebDriver driver){
        this.driver= driver;
    }

    public Boolean hasResults(){
        List<?> results = driver.findElements(productTitles);
        return results.size() > 0;
    }
    public boolean isSearchKeywordInUrl(String keyword){
        return driver.getCurrentUrl().contains("s=" + keyword);
    }
    public String getHeadingText(){
        return driver.getTitle();
    }

}
