package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignment {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	driver.findElement(By.linkText("Register")).click();
	driver.findElement(By.id("gender-male")).click();
	driver.findElement(By.id("FirstName")).sendKeys("vignesh");
    driver.findElement(By.name("LastName")).sendKeys("M");
    driver.findElement(By.id("Email")).sendKeys("vignesh9864m@gmail.com");
    driver.findElement(By.id("Password")).sendKeys("vicky001");
    driver.findElement(By.id("ConfirmPassword")).sendKeys("vicky001");
    driver.findElement(By.id("register-button")).click();
    
	}
}