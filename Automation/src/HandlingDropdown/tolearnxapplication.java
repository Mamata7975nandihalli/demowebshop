package HandlingDropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class tolearnxapplication {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://x.com/");
	driver.findElement(By.xpath("(//div[@dir=\"ltr\"])[6]")).click();
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("mama");
	driver.findElement(By.xpath("//input[@type='email']")).sendKeys("mama@630");
	WebElement ele = driver.findElement(By.id("SELECTOR_1"));
	 Select s = new Select(ele);
	 s.selectByVisibleText("January");
	WebElement day = driver.findElement(By.id("SELECTOR_2"));
	Select d = new Select(day);
	d.selectByValue("3");
	 WebElement c = driver.findElement(By.id("SELECTOR_3"));
	 Select h = new Select(c);
	 h.selectByVisibleText("2025");
	 h.deselectAll();
	 

	 
}
}
