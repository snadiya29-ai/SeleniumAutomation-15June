package org.wipro.automation.rediffmail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BrowserControl
{

	@Test
	public void tc01_login_validation() throws Exception
	{
		
		//WebDriver abc = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		
		driver.navigate().to("https://www.saucedemo.com/");
		
		Thread.sleep(3000);
		
		driver.navigate().back();
		
		Thread.sleep(3000);
		
		driver.navigate().forward();
		
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		
		//driver.close();
		
		driver.quit();  //will close all the open window by automated test software
		
		
		
	}
	
	
}
