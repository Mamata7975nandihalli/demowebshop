package TestNGAssighnment;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Test;

import net.bytebuddy.build.Plugin.Factory.UsingReflection.Priority;

public class CreateAccounts {
	@Test(priority=1,invocationCount=3)
	public void createAccount() {
		
		Reporter.log("create account successfully",true);
		 
	}
		
		
			@Test(priority=2,invocationCount=4,threadPoolSize = 4)
			public void EditAccount() {
		
			
			Reporter.log(" account edit successfully",true);
			
			}
			
			@Test(priority=3,enabled = false) 
				public void deleteAccount() {
			
					Reporter.log("account delete successfull",true);
			
				}
			}
			 



