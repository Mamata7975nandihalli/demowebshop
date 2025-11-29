package task1;

import java.awt.Desktop.Action;
import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class yonobusinesssbi {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		driver.findElement(By.id("userName")).sendKeys("Mamata");
		driver.findElement(By.id("password")).sendKeys("Mamata@12");
		WebElement ele = driver.findElement(By.xpath("//button[@tabindex=\"0\"]"));
		
	Actions a=new Actions(driver);
	a.clickAndHold().perform();
		
		}

	
	
	}
	


