package org.wipro.automation.rediffmail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class CaldendarControl
{

	
	@Test
	public void calendar_icon() throws Exception
	{
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.agoda.com/");

		driver.findElement(By.cssSelector("[data-selenium='checkInText']")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("[data-selenium-date='2026-06-06']")).click();
		
		driver.findElement(By.cssSelector("[data-selenium-date='2026-06-07']")).click();
	
	}
	
	@Test(enabled=false)
	public void calendar_textbox() throws Exception
	{
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/calendars/");
		driver.findElement(By.xpath("//input[contains(@id,'selectorenteradate')]")).sendKeys("2000-05-10");
		
		driver.findElement(By.cssSelector("[aria-label='Wed May 10 2000Use the space key to select the date.']")).click();
				
	}
	
	
}
