package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.wipro.automation.saucedemo.utilties.ReadPropFiles;

public class LoginPage_PF 
{

	WebDriver driver;
	
	public LoginPage_PF(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="login1")
	WebElement username_textbox;
	
	@FindBy(name="passwd")
	WebElement password_textbox;
	
	
	@FindBy(id="remember")
	WebElement rem_checkbox;
	

	
	@FindBy(className="signin-btn")
	WebElement login_bttn;
	

	public void enter_username_text(String uname) throws Exception
	{
		//WebElement username_textbox = driver.findElement(By.id("login1"));
		username_textbox.sendKeys(uname);
	}
	
	public void enter_password_text(String pass) throws Exception
	{
		//WebElement password_textbox = driver.findElement(By.name(ReadPropFiles.readelement("signin_password_name")));
		password_textbox.sendKeys(pass);
	}
	
	public void click_remember_checkbox() throws Exception
	{
		//WebElement rem_checkbox = driver.findElement(By.id(ReadPropFiles.readelement("signin_checkbox_id")));
		rem_checkbox.click();
	}
	
	public void click_login_button() throws Exception
	{
		//WebElement login_bttn = driver.findElement(By.className(ReadPropFiles.readelement("signin_login_class")));
		login_bttn.click();
	}
	
}
