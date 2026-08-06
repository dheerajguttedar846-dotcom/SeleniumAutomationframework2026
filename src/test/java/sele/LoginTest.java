package sele;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



public class LoginTest {

    WebDriver driver = new ChromeDriver();

    @Test(priority = 1)
    public void openWebsite() {
        driver.get("https://www.google.com");
        System.out.println("Website Opened");
    }

    @Test(priority = 2)
    public void searchProduct() {
        System.out.println("Searching Product");
    }

    @Test(priority = 3)
    public void addToCart() {
        System.out.println("Added To Cart");
    }

    @Test(priority = 4)
    public void checkout() {
        System.out.println("Checkout Completed");
        driver.quit();
    }
}