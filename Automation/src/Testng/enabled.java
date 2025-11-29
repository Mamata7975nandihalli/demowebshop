package Testng;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Reporter;
	import org.testng.annotations.Test;

	public class enabled {
		//@Test(priority=-1,invocationCount=5,)
		@Test(priority=1,invocationCount = 5,threadPoolSize = 5,enabled = false)
		public void register() {
			WebDriver driver = new ChromeDriver();
			driver.get("https://demowebshop.tricentis.com/register");
			Reporter.log("register successfull",true);
		}
		//@Test(priority=-6)
		@Test(priority = 2)
		public void login() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://demowebshop.tricentis.com/login");
			Reporter.log("login successfull",true);
		}

	}



