package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragandDrop {
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
	}
	
	@Test
	public void dropDown()
	{
		WebElement bank1=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement account1=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		Actions act=new Actions(driver);
		act.dragAndDrop(bank1, account1).perform();
		
		WebElement amt1=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement debitamount1=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
		act.dragAndDrop(amt1, debitamount1).perform();
		
		WebElement sales1=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement creditamount=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		act.dragAndDrop(sales1, creditamount).perform();
		
		WebElement amt2=driver.findElement(By.xpath("//*[@id='products']/div/ul/li[2]/a"));
		WebElement salesamount=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		act.dragAndDrop(amt2, salesamount).perform();
		
		Boolean display=driver.findElement(By.xpath("//*[@id=\"equal\"]/a")).isDisplayed();
		if(display)
		{
			System.out.println("perfect message is displayed");
		}
		else
		{
			System.out.println("not displayed");
		}
	}

}
