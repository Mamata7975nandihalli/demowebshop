package practice;

import java.awt.Window;
import java.time.Duration;

import javax.swing.text.Position;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class togetwebdriver{
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		//String title = driver.getTitle();
		//System.out.println(title);
		//String url = driver.getCurrentUrl();
		//System.out.println(url);
	    //String source = driver.getPageSource();
	    //System.out.println(source);
	    //Dimension size = driver.manage().window().getSize();
	    //System.out.println(size.getHeight());
	    //System.out.println(size.getWidth());
	    //driver.manage().window().setSize(new Dimension(100, 200));
	    //Point Position = driver.manage().window().getPosition();
	    //System.out.println(Position.getX());
	    //System.out.println(Position.getY());
	    //driver.manage().window().setPosition(new Point(20, 300));
		String windowid = driver.getWindowHandle();
		System.out.println(windowid);
		driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("mobiles");
		//driver.findElement(By.xpath(""))
		
	}

}
