package draganddrop; 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TestNG {
	@FindBy(xpath = "(//iframe[@class='demo-frame'])[1]")
	private WebElement frame;
	
	@FindBy(xpath = "//img[@alt='The peaks of High Tatras']")
	private WebElement img1;
	
	@FindBy(xpath = "//img[@alt='The chalet at the Green mountain lake']")
	private WebElement img2;
	
	
	@FindBy(xpath = "//div[@id='trash']") 
	private WebElement trash;
	
	
	@FindBy(xpath = "//a[text()='CheatSheets']")
	private WebElement cheatsheets;
	
	@FindBy(xpath = "//a[text()='SQL Cheat Sheet']")
	private WebElement sqlcheatsheet;
	
	@FindBy(xpath = "(//img[@class='wp-block-jetpack-slideshow_image wp-image-6452 ls-is-cached lazyloaded'])[2]")
	private WebElement scroll;
	
public TestNG(WebDriver driver) {
	PageFactory.initElements(driver,this);
	
	
	
}



public WebElement getFrame() {
	return frame;
}



public WebElement getCheatsheets() {
	return cheatsheets;
}



public WebElement getSqlcheatsheet() {
	return sqlcheatsheet;
}



public WebElement getScroll() {
	return scroll;
}



public WebElement getImg1() {
	return img1;
}

public WebElement getImg2() {
	return img2;
}

public WebElement getTrash() {
	return trash;
}

public WebElement getframe() {
	// TODO Auto-generated method stub
	return null;
}

}

