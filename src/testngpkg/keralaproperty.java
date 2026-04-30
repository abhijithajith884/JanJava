package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class keralaproperty {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver= new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@Parameters({"username","password"})
	@Test
	public void test(String username,String password)
	{
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys(username);
		driver.findElement(By.xpath("//input[@name='upass']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='sub_logbtn']")).click();
		
	}

}
