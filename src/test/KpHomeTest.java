package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Baseclass;
import page.KpHomePage;


public class KpHomeTest extends Baseclass {
	
	@Test
	public void test()
	{
		KpHomePage home=new KpHomePage(driver);
		String actualtitle=home.homePageTitleVerify();
		Assert.assertEquals(actualtitle, "My Properties");
	}
	

}
