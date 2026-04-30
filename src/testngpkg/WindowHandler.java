package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandler {
	WebDriver driver;
	
	@BeforeTest
	public void beforeTest()
	{
		driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/popup.php");
	}
	
	@Test
	
	public void test()
	{
		String parentWindow = driver.getWindowHandle();
		
		System.out.println("Parent Window Title" + driver.getTitle());
		driver.findElement(By.xpath("/html/body/p/a")).click();
		
		
		Set<String> allWindowHandles = driver.getWindowHandles();
		
		for (String handle :allWindowHandles) 
		{
			if(!handle.equalsIgnoreCase(parentWindow)) 
			{
				driver.switchTo().window(handle);
				driver.findElement(By.xpath("/html/bodyform/table/tbody/tr[5]/td[2]/input")).sendKeys("abhi@gmail.com");
				driver.close();
			}
			
			driver.switchTo().window(parentWindow);
			
		}
	}

}
