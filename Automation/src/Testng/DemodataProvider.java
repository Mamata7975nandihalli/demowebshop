package Testng;

import org.testng.annotations.DataProvider;

public class DemodataProvider {
	@DataProvider
	public Object[][] getdata(){
		Object[][]data= {{"standard_user","secret_sauce"},{"locked_out_user","secret_sauce"},
				{"problem_user","secret_sauce"},{"performance_glitch","secret_sauce"},
				{"error_user","secret_sauce"},{"visual_user","secret_sauce"}}; return data;}

		
	

		}
		
