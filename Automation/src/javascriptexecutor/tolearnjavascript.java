package javascriptexecutor;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.io.FileHandler;

public class tolearnjavascript {
	public static void main(String[] args) throws InterruptedException, IOException {
		String time = LocalDate.now().toString().replace(":","-");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/");
		Thread.sleep(2000);
		 JavascriptExecutor js=(JavascriptExecutor)driver;
		 js.executeScript("window.scrollBy(0,1000)");
		 TakesScreenshot ts=(TakesScreenshot) driver;
		 File temp = ts.getScreenshotAs(OutputType.FILE);
		 
		 File dest = new File("./TakeScreenShot/image_"+time+".png");
		 
		 FileHandler.copy(temp, dest);
		 Thread.sleep(2000);
		 js.executeScript("window.scrollTo"(0,)
		 TakesScreenshot ts=(TakesScreenshot) driver;
		 File temp1 = ts.getScreenshotAs(OutputType.FILE);
		 
		 File dest1 = new File("./TakeScreenShot/image_"+time+".png");
		 
		 FileHandler.copy(temp1, dest1);
	
	
		 
	} 

}
