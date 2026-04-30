package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathRishiherbalindia {
	ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
	}
	
	@Test
	public void test()
	{
		driver.findElement(By.xpath("//*[@id='menu']/ul/li[2]/a")).click();
		driver.findElement(By.xpath("//input[@id='outOfStockFilter']")).click();
		driver.findElement(By.xpath("//input[@name='query']")).sendKeys("Super health"Keys.ENTER);
	}


}
