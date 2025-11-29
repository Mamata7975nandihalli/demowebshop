import java.io.IOException;
import java.time.LocalDate;

import org.openqa.selenium.By;
import java.io.File;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class toearnexam1 {
    public static void main(String[] args) throws InterruptedException, IOException {
    	String time = LocalDate.now().toString().replace(":","-");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.vtiger.com/vtigercrm/");
        Thread.sleep(3000);
        WebElement username = driver.findElement(By.id("username"));
        username.clear();
        username.sendKeys("Selenium");
        Thread.sleep(1000);
        WebElement password = driver.findElement(By.id("password"));
        password.clear();
        password.sendKeys("test@123");
        Thread.sleep(1000);

        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);

        WebElement errorMsg = driver.findElement(By.cssSelector("span.failureMessage"));
        System.out.println("Error message: " + errorMsg.getText());
        String color = errorMsg.getCssValue("color");
        System.out.println("Error message color: " + color);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);
        WebElement vtigerLink = driver.findElement(By.linkText("vtiger"));
        js.executeScript("arguments[0].click();", vtigerLink);
        Thread.sleep(3000);
        WebElement trainingLink = driver.findElement(By.partialLinkText("Training"));
        js.executeScript("arguments[0].scrollIntoView(true);", trainingLink);
        Thread.sleep(2000);
        js.executeScript("arguments[0].click();", trainingLink);
        Thread.sleep(5000);
        TakesScreenshot ts=(TakesScreenshot) driver;
   	 File temp = ts.getScreenshotAs(OutputType.FILE);
   	 File dest = new File("./TakeScreenShot/image_"+time+".png");
   	 
   	 FileHandler.copy(temp, dest);
}
}

