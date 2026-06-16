package org.wipro.automation.rediffmail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//to format this code - ctrl+shift+f



public class First_Automation {

	
	WebDriver driver;
	
	
	@BeforeMethod
	public void launchBrowser() {
		// WebDriver abc = new ChromeDriver(); //launch the chrome browser

		
		driver= new EdgeDriver(); // launch the edge browser

		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		//page load timeout 
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		String exp_login_title = "Rediffmail - Free Email for Login with Secure Access";
		String act_login_title = driver.getTitle();
		
		//System.out.println(act_login_title);
		
		
		Assert.assertEquals(act_login_title, exp_login_title);
		
		String act_login_url = driver.getCurrentUrl();
		System.out.println(act_login_url);

		driver.manage().window().maximize();
		
		
	}

	@AfterMethod
	public void closeBrowser() {
		//driver.quit();
		
		
	}

	@Test(enabled=false)
	public void tc01_registration_validation() {

		driver.findElement(By.linkText("Get a new Rediffmail ID")).click();

		
		
		
		String exp_full_name_box = "Enter your full name";
		
		String act_fullname_box = driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).getAttribute("placeholder");
		
		Assert.assertEquals(act_fullname_box, exp_full_name_box);
		
		driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("David Seo");

		driver.findElement(By.xpath("//label[text()='Female']")).click();

		Select dob_month = new Select(driver.findElement(By.cssSelector("[class='middle month']")));

		dob_month.selectByIndex(3); // March
		dob_month.selectByValue("06"); // June
		dob_month.selectByVisibleText("AUG");
		
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		
		Select hintq = new Select(driver.findElement(By.xpath("//select[contains(@name,'hintq')]")));
		
		
		WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.xpath("//select[contains(@name,'hintq')]")), "Select from the list"));
		
		hintq.selectByVisibleText("What is the name of your first school?");

		// dob_month.deselectAll();

	}

	@Test
	public void tc02_login_validation() {

		
		String exp_rediffmailid = "Rediffmail ID :";
		
		String act_rediffmailid = driver.findElement(By.xpath("//label[text()='Rediffmail ID :']")).getText();
		
		Assert.assertEquals(act_rediffmailid, exp_rediffmailid);
		
		
		WebElement username_textbox = driver.findElement(By.id("login1"));
		username_textbox.sendKeys("it_john");

		username_textbox.clear();

		username_textbox.sendKeys("David");

		driver.findElement(By.name("passwd")).sendKeys("pass1234");

		System.out.println(driver.findElement(By.cssSelector("[type='checkbox']")).isSelected());  //true
		
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		
		System.out.println(driver.findElement(By.cssSelector("[type='checkbox']")).isSelected());  //false

		// driver.findElement(By.className("signin-btn")).click();
		
		System.out.println(driver.findElement(By.className("signin-btn")).isEnabled());
		
		System.out.println(driver.findElement(By.className("signin-btn")).isDisplayed());
		
		System.out.println(driver.findElement(By.className("signin-btn")).getLocation());
		
	//	System.out.println(driver.getPageSource());

	}

}
