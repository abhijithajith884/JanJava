package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.base.Verify;

public class LinkCount {
	ChromeDriver driver;
	
	@BeforeEach
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://google.com");
	}
	
	@Test
	public void test()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links="+li.size());
	
	
	for(WebElement ele:li)
	{
		String link=ele.getAttribute("href");
		Verify(link);
	}
	
	}

	public void Verify(String link) {
	try
	{
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		if(con.getResponseCode()==200)
		{
			System.out.println("Response code is 200 :Successfull--"+ link);
		}
		else if(con.getResponseCode()==404)
		{
			System.out.println("Response code is 404 :Broken link--"+link);
		}
		else
		{
			System.out.println("Other response code");
		}
	}
	catch (Exception)	
	}
	
	
