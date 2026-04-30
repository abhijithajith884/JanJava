package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parametriation {
	
@Parameters({"tool"})	
@Test
public void test(String tool)
{
	System.out.println("value is "+tool);
}

}
