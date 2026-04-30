package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AleartHandilingpgm {
	
	ChromeDriver driver;
	@BeforeEach
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/User/OneDrive/Documents/index.html");
	}
	
	@Test
	public void alerttest()
	{
		driver.findElement(By.xpath("/html/body/input[1]")).click();
	Alert a= driver.switchTo().alert();
	String altertext=a.getText();
	a.accept();
	
	
	System.out.println("Alerttext="+altertext);
	      driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("arya");
	      driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("123");
	}
	

}
