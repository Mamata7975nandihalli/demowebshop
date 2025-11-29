package javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tolearnscrolldown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/");
		Thread.sleep(2000);
		 JavascriptExecutor js=(JavascriptExecutor)driver;
		 js.executeScript(" window.scrollBy(0,document.body.scrollHeig)");	
		 Thread.sleep(2000);
		 js.executeScript("history.go()");
		 WebElement login = driver.findElement(By.xpath("//span[text()='Login/SignUp']"));
		 js.executeScript("arguments[0].click()",login);
		 WebElement tel = driver.findElement(By.xpath("//input[@inputmode='tel']"));
		 js.executeScript("arguments[0],value='7975293481'" ,tel);
	}
}

