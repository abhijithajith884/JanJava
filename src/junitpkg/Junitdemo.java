package junitpkg;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Junitdemo {
	
	
	@BeforeEach
	public void setUp()
	{
		System.out.println("Open browser");
	}
	
	@Test
	public void test1()
	{
		System.out.println("Test1");
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test2");
	}
	
	@AfterEach
	public void tearDown()
	{
		System.out.println("close browser");
	}

}
