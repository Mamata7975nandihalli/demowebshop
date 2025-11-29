package Assignments;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Assignment22 {


	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./TestData/common.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String url = prop.getProperty("url");
		System.out.println(url);
		String email = prop.getProperty("Email");            
		String pass = prop.getProperty("password");
		
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(url);
		//driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.id("email")).sendKeys(email);
		driver.findElement(By.id("pass")).sendKeys(pass); 
		TakesScreenshot ts=(TakesScreenshot) driver;
		 File temp = ts.getScreenshotAs(OutputType.FILE);
		 
		 File dest = new File("./TakeScreenShot/image1.png");
		 
		 FileHandler.copy(temp, dest);
		 
		
		
		
		
		
	}

}
  