package org.wipro.automation.saucedemo.data;

import org.testng.annotations.DataProvider;

public class TestDataAuto
{

	@DataProvider(name="login")
	public Object[][] login_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};  //1-D array
		Object[][] data3 = {{"user1","pass1"},{"user2","pass2"},{"user3","pass3"}};  //2-D array
		return data3;
		
	}
	
	@DataProvider(name="register")
	public Object[][] register_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};  //1-D array
		Object[][] data3 = {{"john Seo","john.seo", "MAY"},{"David Martin","david.martin","APR"},{"Neena Thakar","neena.thankr","AUG"}};  //2-D array
		return data3;
		
	}
	
}
