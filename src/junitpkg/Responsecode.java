package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.jupiter.api.Test;

public class Responsecode {

	String link="http://www.google.com";
	@Test
	public void code() throws Exception
	{
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection) ob.toURL().openConnection();
		int code= con.getResponseCode();
		if(code==200)
		{
			System.out.println("response is sucess"+code);
		}
		else
		{
			System.out.println("invalid"+code);
		}
	}

}
