package Company;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Accenture {
	@Test
	public void launch() {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.accenture.com/in-en");
		
	}

}




