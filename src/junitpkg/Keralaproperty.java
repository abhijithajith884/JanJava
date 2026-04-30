package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@Test
	public void login()
	{
		WebElement username=driver.findElement(By.id("ulogin"));
		username.sendKeys("abc@gmail.com");
		
		driver.findElement(By.name("upass")).sendKeys("abc123");
		driver.findElement(By.id("sub_logbtn")).click();
	}

}
