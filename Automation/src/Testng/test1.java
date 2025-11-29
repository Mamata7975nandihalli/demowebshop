package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class test1 {
	@Test
	public void register()
	{
		Reporter.log("register testcase executed",true);
	}
	@Test
	public void login() {
		Reporter.log("login testcase executed",true);
		
	}

}
