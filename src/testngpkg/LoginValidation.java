package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginValidation {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void hover()
	{
		driver.findElement(By.id("ulogin")).sendKeys("abhijithajith884@gmail.com");
	    driver.findElement(By.id("upass")).sendKeys("123456789");
	    driver.findElement(By.id("sub_logbtn")).click();
	    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.urlContains("myhome"));
	    String currenturl =driver.getCurrentUrl();
	    String expurl="https://keralaproperty.in/member/myhome/";
	    Assert.assertEquals(currenturl, expurl);
	}
	

}
