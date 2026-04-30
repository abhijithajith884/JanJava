package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAmazon {
	
	
ChromeDriver driver;

  @BeforeEach
  public void setUp()
  {
	  driver=new ChromeDriver();
	  driver.get("http://www.amazon.in");
  }

}
