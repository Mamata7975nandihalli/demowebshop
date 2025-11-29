package Interview;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import javax.lang.model.element.Element;

public class Flipkart {
  

	public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://www.flipkart.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            By closeBtn = By.cssSelector("button._2KpZ6l._2doB4z");

            try {
                WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(closeBtn));
                closePopup.click();
                System.out.println("Login popup closed successfully.");
            } catch (Exception e) {
                System.out.println("Login popup did not appear.");
            }

        } finally {
         WebElement brand = driver.findElement(By.xpath("//input[@title=\'Search for Products, Brands and More\']"));
         brand.sendKeys("Bluetooth speakers");
         brand.click();
         
        	
           driver.findElement(By.xpath("//div[text()='Brand']"));
          
        WebElement boAt = driver.findElement(By.xpath("//div[text()='boAt']"));
        System.out.println(boAt.isSelected());
        boAt.click();
        
		  //Select s=new Select(boAt);
          
		  //s.selectByValue("boAt");
		  //System.out.println()
		  
       
           
        }
    }
}