package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    protected WebDriver driver;
    private WebDriverWait wait;

    private By usernameInput = By.id("reg_username");
    private By emailInput = By.id("reg_email");
    private By passwordInput = By.id("reg_password");
    private By registerBtn = By.name("register");

    private By successMessage = By.cssSelector(".woocommerce-MyAccount-content");
    private By errorMessage = By.cssSelector(".woocommerce-error li");

    public RegisterPage(WebDriver driver){
        this.driver = driver;
        this.wait= new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void enterUsername(String username){
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        driver.findElement(usernameInput).sendKeys(username);
    }
    public void enterEmail(String email){
        driver.findElement(emailInput).sendKeys(email);
    }
    public void enterPassword(String password){
        driver.findElement(passwordInput).sendKeys(password);
    }
    public void clickRegister(){
        driver.findElement(registerBtn).click();
    }
    public String getSuccessText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).getText();
    }
    public String getErroText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
}
