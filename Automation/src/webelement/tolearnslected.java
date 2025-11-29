package webelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tolearnslected {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	WebElement element = driver.findElement(By.xpath("//label[text()='Excellent']/..//input[@name=\"pollanswers-1\"]"));
	System.out.println(element.isSelected());
	
	element.click();
	
	System.out.println(element.isSelected());
}
}
