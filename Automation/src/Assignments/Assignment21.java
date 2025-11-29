package Assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment21 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/");
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='fullName']")).sendKeys("Mamata");Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='emailId']")).sendKeys("mamata@gmail.com");Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("mamata@12");Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("1234567891");Thread.sleep(2000);
		WebElement city = driver.findElement(By.xpath("//select[@id='city']"));
		Select s=new Select(city);
		s.selectByVisibleText("Bangalore");
		
		//driver.findElement(By.xpath("//input[contains(@id,'resume')]")).sendKeys("‪‪C:\\Users\\APPLE\\Desktop\\resumeAI.pdf");
		
		WebElement upload = driver.findElement(By.id("resume"));
        upload.sendKeys("C:\\Users\\APPLE\\Desktop\\resumeAI.pdf");
        Thread.sleep(2000);
		
		
		WebElement skills = driver.findElement(By.xpath("//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl  css-1pq709o']"));
		Select s1 =new Select(skills);
		s1.selectByVisibleText("HTML");

}
}
