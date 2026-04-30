package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgdemo {
	
//	@beforesuite
//	@beforetest
//	@beforeclass
//	@beforemethod
//	@test
//	@aftermethod
//	@afterclass
//	@aftertest
//	@aftersuite
	
	@BeforeTest(alwaysRun = true)
	public void setUp()
	{
		System.out.println("browser open");
	}
	
	@BeforeMethod(alwaysRun = true)
	public void url()
	{
		System.out.println("url loading");
	}

	@Test(priority = 3,groups = {"sanity","smoke"})
	public void test1()
	{
		System.out.println("test1");
	}
	
	@Test(priority = 1,groups = {"smoke"})
	public void test2()
	{
		System.out.println("test2");
	}
	
	@Test(priority = 4,groups = {"regression"})
	public void test3()
	{
		System.out.println("test3");
	}
	
	@Test(priority = 2,groups = {"regression"})
	public void test4()
	{
		System.out.println("test4");
	}
	
	@Test(groups = {"sanity"})
	public void test5()
	{
		System.out.println("test5");
	}
	
	@Test(groups = {"sanity"})
	public void test6()
	{
		System.out.println("test6");
	}
	
	@AfterMethod
	public void report()
	{
		System.out.println("aftrmthd report");
	}
	
	@AfterTest
	public void tearDown()
	{
		System.out.println("close browser");
	}
}

