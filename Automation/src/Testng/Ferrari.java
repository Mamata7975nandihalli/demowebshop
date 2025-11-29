package Testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Ferrari {
	@Test
	public void launch() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.ferrari.com/en-IN");
	}

}


