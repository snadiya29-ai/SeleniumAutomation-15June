package org.wipro.automation.saucedemo.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.wipro.automation.saucedemo.utilties.ReadPropFiles;

public class Initiatition 
{

	public WebDriver driver;
	
	@BeforeMethod
	public void launchbrowser() throws Exception
	{
		
		if(ReadPropFiles.readconfig("Browsername").equalsIgnoreCase("Chrome"))
		{
			ChromeOptions co = new ChromeOptions();
			co.addArguments("--incognito");
			
			driver = new ChromeDriver(co);
		}
		
		else if(ReadPropFiles.readconfig("Browsername").equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		}
		
		else if(ReadPropFiles.readconfig("Browsername").equalsIgnoreCase("Safari"))
		{
			driver = new SafariDriver();
		}
		
		else
		{
			driver = new ChromeDriver();
		}
		
		
		driver.get(ReadPropFiles.readconfig("ApplicationURL"));
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
	}
	
	@AfterMethod
	public void closebrowser()
	{
		//driver.quit();
	}
	
}
