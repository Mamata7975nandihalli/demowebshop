package Assignments;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment20 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.careinsurance.com/rhicl/proposalcp/renew/index-care");
	
	driver.findElement(By.xpath("//input[@id='policynumber']")).sendKeys("12345");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@id='dob']")).click();
	Thread.sleep(2000);
	WebElement month = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
	Select s=new Select(month);
	s.selectByIndex(4);
	Thread.sleep(2000);
	WebElement year = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
	Select s1=new Select(year);
	s1.selectByIndex(27);
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[@data-date='16']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@id='alternative_number']")).sendKeys("6381463849");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[text()='Lets Renew']")).click();
	Thread.sleep(4000);
	driver.quit();
}
}