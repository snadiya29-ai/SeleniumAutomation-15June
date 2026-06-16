package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.Initiatition;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;

public class LoginScenario extends Initiatition
{
	//driver (parent class)
	
	@Test
	public void TC02_Account_Login() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_text("john.seo");
		login.enter_password_text("pass1234");
		login.click_remember_checkbox();
		login.click_login_button();
		
		//because "this.driver" is null
	}
	
}
