package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Correct locators
    private By searchInput = By.cssSelector("input.search-field");
    private By searchButton = By.cssSelector("button.search-submit");

    private By cartIcon = By.cssSelector("a[title='View your shopping cart']");

    private By miniCart = By.cssSelector("ul.cart_list");

    public HomePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public LoginPage clickAccount(){
        driver.findElement(By.linkText("Account")).click();
        return new LoginPage(driver);
    }
//this is for clicking the store
    public Store clickStore(){
        driver.findElement(By.linkText("Store")).click();
        return new Store(driver);
    }
//    this is to hover in checkout button oN Menu
    public void hover(){

        wait.until(ExpectedConditions.presenceOfElementLocated(cartIcon));

        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(cartIcon)).perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.widget_shopping_cart_content p")
        ));
    }

    public SearchResultsPage searchProduct(String productName){

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        );
        searchBox.clear();
        searchBox.sendKeys(productName);

        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();

        return new SearchResultsPage(driver);
    }
}
