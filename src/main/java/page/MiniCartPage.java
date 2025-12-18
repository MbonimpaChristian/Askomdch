package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MiniCartPage {

    private WebDriver driver;

    private By miniCartContainer =
            By.cssSelector("div.widget_shopping_cart_content p");

    private By cartItems =
            By.cssSelector("li.mini_cart_item");

    public MiniCartPage(WebDriver driver){
        this.driver = driver;
    }

    public boolean isMiniCartVisible(){
        return driver.findElement(miniCartContainer).isDisplayed();
    }

    public int getNumberOfItems(){
        List<WebElement> items = driver.findElements(cartItems);
        return items.size(); // safe even if 0
    }
}
