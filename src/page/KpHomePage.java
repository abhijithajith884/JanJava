package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KpHomePage {
	
	WebDriver driver;
	
	@FindBy(xpath = "/html/body/div[3]/div/div/div[2]/div[1]/div[1]/h2")
	WebElement myProperty;
	
	public KpHomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this );
	}
	
	public String homePageTitleVerify()
	{
	return driver.getTitle();
	}
	
    

}
