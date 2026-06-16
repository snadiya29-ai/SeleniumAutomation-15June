package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.saucedemo.utilties.ReadPropFiles;

public class RegistrationPage 
{

	WebDriver driver;
	
	public RegistrationPage(WebDriver driver) 
	{
		this.driver=driver;
	}
	
	public void click_new_user_newrediffmailid() throws Exception
	{
		WebElement link_redifffmailid = driver.findElement(By.cssSelector(ReadPropFiles.readelement("signin_getnewrediffmail_css")));
		link_redifffmailid.click();
	}
	
	public void enter_fullname_text(String fname) throws Exception
	{
		WebElement fullname_textbox = driver.findElement(By.cssSelector(ReadPropFiles.readelement("register_fullname_css")));
		fullname_textbox.sendKeys(fname);
	}
	
	public void enter_emailid_text(String email) throws Exception
	{
		WebElement email_textbox = driver.findElement(By.cssSelector(ReadPropFiles.readelement("register_email_css")));
		email_textbox.sendKeys(email);
	}
	
	public void select_dob_month(String month) throws Exception
	{
		WebElement dob_month_element = driver.findElement(By.xpath(ReadPropFiles.readelement("register_dob_month_xpath")));
		
		Select dob_mon = new Select(dob_month_element);
		
		dob_mon.selectByVisibleText(month);
	}
	
	
	
	
	
	
	
}
