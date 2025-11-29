package draganddrop;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class globalpage {  private WebElement frame;

// TestNG class

    @Test
    public void demo() throws IOException {   // Test case

        // Load properties file
        FileInputStream fis = new FileInputStream("./TestData/global.properties");
        Properties prop = new Properties();
        prop.load(fis);

        String URL = prop.getProperty("url");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();                                                                                                                     
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get(URL);

        // Create object for POM class
        globalpage gp = new globalpage();

        // Switch to frame
        WebElement frame = gp.getframe();
        driver.switchTo().frame(frame);

        // Perform drag and drop
        Actions act = new Actions(driver);
        act.dragAndDrop(gp.getImg1(), gp.getTrash(frame)).perform();
        act.dragAndDrop(gp.getImg2(), gp.getTrash(frame)).perform();
    }

	private WebElement getTrash(WebElement frame) {
	
		// TODO Auto-generated method stub
		return frame;
	}

	private WebElement getImg2() {
		
		// TODO Auto-generated method stub
		return frame;
	}

	private WebElement getImg1() {
		// TODO Auto-generated method stub
		return frame;
	}

	private WebElement getframe() {
		// TODO Auto-generated method stub
		return frame;
	}
}

 


 