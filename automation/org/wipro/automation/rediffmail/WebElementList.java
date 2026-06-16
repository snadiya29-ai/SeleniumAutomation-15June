package org.wipro.automation.rediffmail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class WebElementList
{

	
	@Test
	public void product_list() throws Exception
	{
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		 // Open Application
        driver.get("https://www.saucedemo.com/");

        // Maximize browser
        driver.manage().window().maximize();

        // Identify Username field and enter username
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");

        // Identify Password field and enter password
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");

        // Click Login button
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();
        
        Thread.sleep(2000);
        
		List<WebElement> productlist = driver.findElements(By.xpath("//div[@class='inventory_item_name ']"));
		
		
		System.out.println(productlist.size());
		
		//System.out.println(productlist.get(3).getText());
		
		for(WebElement list: productlist)
		{
			System.out.println(list.getText());
		}
		
		productlist.get(3).click();
		
		//java.lang.IndexOutOfBoundsException: Index 3 out of bounds for length 0
	
	}}
