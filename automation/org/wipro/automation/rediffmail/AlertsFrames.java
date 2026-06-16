package org.wipro.automation.rediffmail;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//to format this code - ctrl+shift+f



public class AlertsFrames {

	
	WebDriver driver;
	
	
	@Test(enabled=true)
	public void handleAlerts() throws Exception {
		// WebDriver abc = new ChromeDriver(); //launch the chrome browser

		
		driver= new EdgeDriver(); // launch the edge browser
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.className("signin-btn")).click();
		
		driver.switchTo().alert().accept();
		
		CaptureScreenshot.testresults(driver,"handleAlerts");
		

	}
	
	@Test
	public void handleFrames() throws Exception {
		// WebDriver abc = new ChromeDriver(); //launch the chrome browser

		
		driver= new EdgeDriver(); // launch the edge browser

		driver.get("https://demoqa.com/frames");
		
		driver.manage().window().maximize();
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		driver.switchTo().frame("frame1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		driver.switchTo().defaultContent();
		
		CaptureScreenshot.testresults(driver,"handleFrames");
		
	}

}
