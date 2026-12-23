package org.Mycompany.Gitworkflow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCase {
	
	WebDriver driver;
	
	
@BeforeTest
	public void setup()
	{
	 ChromeOptions options = new ChromeOptions();
	 options.addArguments("--headless=new");  // Run Chrome in headless mode
	 options.addArguments("--no-sandbox");    //run in docker environment
	 options.addArguments("--disable-dev-shm-usage");  //disable /dev/shm usage
	 System.out.println("Launching Chrome browser in headless mode");
	 
		driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		
	}

@Test
  public void LoginPoitiveTestCase() throws InterruptedException {
	  
	  driver.get("https://the-internet.herokuapp.com/login");
	  
	  driver.findElement(By.name("username")).sendKeys("tomsmith");
	  
	  driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
	  
	  driver.findElement(By.xpath("//*[@id=\"login\"]/button/i")).click();
	  
	  Thread.sleep(5000);
	  
	 
	  
	  // check the current URL after login ends with /secure
	  String actualURL = driver.getCurrentUrl();
	  if(actualURL.endsWith("/secure"))
	  {
		  System.out.println("Test Passed");
	  }
	  else
	  {
		  System.out.println("Test Failed");
	  }
	  
	  assert actualURL.endsWith("/secure") : "Test Failed";
	  

}

@AfterTest
	public void teardown()
	{
		
	}
}


