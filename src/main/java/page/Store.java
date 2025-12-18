package page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

public class Store {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchInput = By.name("s");

private By productList = By.cssSelector("ul.products li");
//    private By categoryDropdown = By.cssSelector("select.orderby");
private By categoryDropdown = By.id("product_cat");


    public Store(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public SearchResultsPage searchProduct(String productName){
        driver.findElement(searchInput).sendKeys(productName + Keys.ENTER);
        return new SearchResultsPage(driver);
    }

//    public void openFirstProduct() {
//        driver.findElement(firstProductLink).click();
//    }
public void openProductByIndex(int index) {
    driver.findElements(productList).get(index).click();
}
    public CategoryPage selectCategory(String categoryName) {
        Select select = new Select(driver.findElement(categoryDropdown));
        select.selectByValue(categoryName);
        return new CategoryPage(driver);
    }

//    public void addFirstProductToCart(){
//        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton))
//                .click();
//    }
}
