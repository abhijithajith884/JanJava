package junitpkg;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junittest1 {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("http://www.facebook.com");
	}
	
	@Test
	public void titleverification()
	{
		String actualtitle=driver.getTitle();
		String exptile="facebook";
		if(actualtitle.equals(exptile))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}
	
	@Test
	public void contentVerification()
	{
		String src=driver.getPageSource();
		if(src.contains("create"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	
	}
	
	@AfterEach
	public void tearDown()
	{
		System.out.println("close broeser");
	}

}
