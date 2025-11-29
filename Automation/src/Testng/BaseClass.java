package Testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	public static WebDriver driver;
		@BeforeTest
		public void openBrowser() {
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--incognito");
			driver=new ChromeDriver(options);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get("https://demowebshop.tricentis.com/");
			Reporter.log("openBrowser",true);
		}
			@BeforeMethod
			public void login() {
				driver.findElement(By.linkText("Log in")).click();
				driver.findElement(By.id("Email")).sendKeys("admin123@email.com");
				driver.findElement(By.id("password")).sendKeys("12345670");
				driver.findElement(By.className("login-button")).click();
			}
				@AfterMethod
				public void logout() {
					driver.findElement(By.linkText("log out")).click();
					Reporter.log("logout",true);
				}
				
					@AfterTest
					public void closeBrowser() {
						driver.quit();
						Reporter.log("close browser",true);
						
					
					
				}
				
				
			
			
			
		
	}


