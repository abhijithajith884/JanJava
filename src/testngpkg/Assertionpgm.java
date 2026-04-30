package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertionpgm {
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void titleVerification()
	{
		String actualTitle= driver.getTitle();
		String exp="Ebay";
		Assert.assertEquals(actualTitle,exp,"title is not matched");
	}
	
	@Test
	public void buttonEnable()
	{
		WebElement search=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]"));
		boolean searchenable=search.isEnabled();
		Assert.assertTrue(searchenable, "it is not enabled");
	}
	
	@Test
	public void textVerification()
	{
		WebElement search=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]"));
		String buttontext=search.getText();
		Assert.assertEquals(buttontext, "Search","Button is not equal");
		
		
		
	}
	

}
