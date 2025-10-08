package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Automate_Web_Login {

		WebDriver wd;
			
		By username=By.name("username");//locator store
		By password=By.name("password");
		
		
		public void enterUsername(String input1)
		{
			wd.findElement(username).sendKeys(input1);
		}

		public void enterPassword(String input2)
		{
			wd.findElement(password).sendKeys(input2);
		}
		public Automate_Web_Login(WebDriver driver)
		{
			this.wd=driver;
		}
	
}
