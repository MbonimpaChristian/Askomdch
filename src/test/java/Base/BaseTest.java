package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://askomdch.com/");
    }

//    @AfterMethod
//    public void tearDown(){
//        driver.quit();
//    }
}














//package Base;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class BaseTest {
//    protected WebDriver driver;
//    public void setUp(){
//        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
//        driver =new ChromeDriver();
//        driver.get("https://askomdch.com/");
//        System.out.println(driver.getTitle());
////        driver.quit();
//    }
//    public static void main(String[] args){
//        BaseTest test = new BaseTest();
//        test.setUp();
//    }
//}
