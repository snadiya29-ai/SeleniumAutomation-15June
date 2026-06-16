package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.Initiatition;
import org.wipro.automation.saucedemo.data.TestDataAuto;
import org.wipro.automation.saucedemo.pages.LoginPage;

public class LoginScenario_DDF extends Initiatition
{
	//driver (parent class)
	
	@Test(dataProvider="login",dataProviderClass=TestDataAuto.class)
	public void TC02_Account_Login(String username, String password) throws Exception
	{
		LoginPage login = new LoginPage(driver);
		
		login.enter_username_text(username);
		login.enter_password_text(password);
		login.click_remember_checkbox();
		//login.click_login_button();
		
		//because "this.driver" is null
	}
	
	
	
}
