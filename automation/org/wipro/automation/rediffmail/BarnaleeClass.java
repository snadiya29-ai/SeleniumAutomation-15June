package org.wipro.automation.rediffmail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class BarnaleeClass
{

	
	

	    public static void main(String[] args) {

	        // Launch Chrome Browser
	        WebDriver driver = new ChromeDriver();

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

	        // Validate successful login
	        String currentURL = driver.getCurrentUrl();

	        if(currentURL.contains("inventory")) {
	            System.out.println("Login Successful");
	        } else {
	            System.out.println("Login Failed");
	        }

	        // Close Browser
	        driver.quit();
	    }
	}
	

