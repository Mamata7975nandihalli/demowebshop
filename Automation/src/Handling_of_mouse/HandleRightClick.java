package Handling_of_mouse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleRightClick {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
driver.findElement(By.xpath("//p[text()='UI Testing Concepts'")).click();
driver.findElement(By.xpath("//section[text()='Button']")).click();
driver.findElement(By.linkText("Right click")).click();

	}

}
