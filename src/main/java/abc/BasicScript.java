package abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicScript {

	public static void main(String[] args) {
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	String abc = driver.getTitle();
	System.out.println("the title is" +   abc);
		driver.findElement(By.id("username")).sendKeys("student");
		
		
driver.findElement(By.id("password")).sendKeys("Password123");
driver.findElement(By.id("submit")).click();
		
	}
	
	
	
}
