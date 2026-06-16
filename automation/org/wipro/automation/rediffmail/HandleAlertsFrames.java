package org.wipro.automation.rediffmail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class HandleAlertsFrames
{

	public void alerts()
	{
		WebDriver driver = new EdgeDriver();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.findElement(By.className("signin-btn")).click();
	}
	
}
