package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryPage {

    private WebDriver driver;
    private By categoryTitle = By.cssSelector("h1[class ='woocommerce-products-header__title page-title']");

    public CategoryPage(WebDriver driver){
        this.driver = driver;
    }

    public String getCategoryTitle(){
        return driver.findElement(categoryTitle).getText();
    }
}
