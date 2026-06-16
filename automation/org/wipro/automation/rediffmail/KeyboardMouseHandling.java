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



public class KeyboardMouseHandling {

	
	WebDriver driver;
	
	
	@Test
	public void mousehandling() {
		// WebDriver abc = new ChromeDriver(); //launch the chrome browser

		
		driver= new EdgeDriver(); // launch the edge browser
		
		driver.get("https://www.mphasis.com/home.html");
		
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
	//	act.doubleClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		//act.contextClick(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
	
		
		//act.click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).perform();
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']"))).perform();
		
		//act.click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).perform();
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).keyUp(Keys.CONTROL).perform();
		
		Set<String> windowsid = driver.getWindowHandles();
		
		System.out.println(windowsid);
		
		Iterator<String> itr = windowsid.iterator();
		
		String win1 = itr.next();
		
		String win2 = itr.next();
		
		driver.switchTo().window(win2);
		
		driver.switchTo().window(win1);
		
		
		//https://demoqa.com/droppable
	//	WebElement source = driver.findElement(By.id(""));
		//WebElement target = driver.findElement(By.id(""));
		
		//act.dragAndDrop(source, target).perform();

		

	}
	
	@Test(enabled=false)
	public void keyboardhandling() {
		// WebDriver abc = new ChromeDriver(); //launch the chrome browser

		
		driver= new EdgeDriver(); // launch the edge browser

		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		act.sendKeys("it_santosh").perform();  //simple keys
		
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).perform();
		
		act.sendKeys(Keys.TAB).perform();
		
		act.sendKeys("pass57517").perform();
		
		//act.sendKeys(Keys.ENTER).perform();
		
	}

}
