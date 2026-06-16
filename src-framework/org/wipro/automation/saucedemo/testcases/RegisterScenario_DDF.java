package org.wipro.automation.saucedemo.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.Initiatition;
import org.wipro.automation.saucedemo.data.TestDataAuto;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.RegistrationPage;

public class RegisterScenario_DDF extends Initiatition
{
	//driver (parent class)
	
	@Test(dataProvider="register",dataProviderClass=TestDataAuto.class)
	public void tc03_NewEmail_Registration_validation(String fullname, String emailid, String month) throws Exception
	{
		RegistrationPage reg = new RegistrationPage(driver);
		
		reg.click_new_user_newrediffmailid();
		reg.enter_fullname_text(fullname);
		reg.enter_emailid_text(emailid);
		reg.select_dob_month(month);
		
		
	}
	
	
	
}
