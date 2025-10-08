package com.test;
import com.google.common.io.Files;
import com.pages.Automate_Web_Login;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Automate_Web_Login_Test {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		//Open Webpage
		WebDriver wd;
		wd=new ChromeDriver();
		//maximize webPage
		wd.manage().window().maximize();
		Automate_Web_Login login=new Automate_Web_Login(wd);
		
		//Fetching data from .properties file
		FileReader file=new FileReader("E:\\SOFTWARE TESTING 2025\\MAVEN_WORKSPACE\\Automate_Web_Project\\Automate_web.properties");
		Properties property=new Properties();
		property.load(file);
		wd.get(property.getProperty("key"));
		Thread.sleep(4000);
		System.out.println("Step1:->Web Page Opened using .properties file");
		
		//ScrollBar
		JavascriptExecutor js=(JavascriptExecutor)wd;
		  js.executeScript("window.scrollBy(0,1000)");
		  Thread.sleep(2000);
		  js.executeScript("window.scrollBy(0,-200)");
		System.out.println("Step2:->Here we used the Scollbar Part");  
		  
		  //Register using locators
		wd.findElement(By.xpath("//*[@id=\"loginPanel\"]/p[2]/a")).click();
		Thread.sleep(1000);
		wd.findElement(By.id("customer.firstName")).sendKeys("Chandrakant");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.lastName")).sendKeys("Sutar");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.address.street")).sendKeys("Ravet");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.address.city")).sendKeys("Pune");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.address.state")).sendKeys("Maharashtra");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.address.zipCode")).sendKeys("411033");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.phoneNumber")).sendKeys("9834762096");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.ssn")).sendKeys("cs123");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.username")).sendKeys("cs1630");
		Thread.sleep(1000);
		wd.findElement(By.id("customer.password")).sendKeys("cs@1630");
		Thread.sleep(1000);
		wd.findElement(By.id("repeatedPassword")).sendKeys("cs@1630");
		Thread.sleep(1000);
		wd.findElement(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")).click();
		System.out.println("Step3:->Here we does the new Registration and If already account is there then directly forward to Login Page:Register Successfully");
		Thread.sleep(5000);
		
		
		//Login using locators and .properties file
			login.enterUsername(property.getProperty("username"));
			login.enterPassword(property.getProperty("password"));
			wd.findElement(By.xpath("//input[@value='Log In']")).click();
			Thread.sleep(2000);
			wd.navigate().refresh();
			Thread.sleep(2000);
			System.out.println("Step4:->Login Successfully");
			
		//Account opening using locators and handling dropdownlist	
			wd.findElement(By.xpath("//a[@href='openaccount.htm']")).click();
			wd.findElement(By.xpath("//select[@id='type']")).click();
			wd.findElement(By.xpath("//select[@id='fromAccountId']")).click();
			Thread.sleep(2000);
			wd.findElement(By.xpath("//input[@value='Open New Account']")).click();
			System.out.println("Step5:->New Account Opening");
			Thread.sleep(5000);
			
		//Screenshot Capture	
			File f1=((TakesScreenshot)wd).getScreenshotAs(OutputType.FILE);
			Files.copy(f1, new File("E:\\SOFTWARE TESTING 2025\\TestNG ScreenShot\\image.jpg"));
			System.out.println("Screenshot taken");
			Thread.sleep(2000);		
			
		//PartiallinkedText
			wd.findElement(By.partialLinkText("Admin Page")).click();
			System.out.println("Step6:-> Open Admin page using PartialLinkText content");
			Thread.sleep(2000);
		//Right click	
			WebElement element=wd.findElement(By.xpath("//a[@href='contact.htm']"));
			Actions action=new Actions(wd);
			action.moveToElement(element).build().perform();
			action.contextClick(element).build().perform();
			System.out.println("Step7:-> We used action class to right click on header Panel");
			Thread.sleep(5000);	
		
		//LogOut	 using locators
			wd.findElement(By.xpath("//a[@href='logout.htm']")).click();
			System.out.println("Step8:->Logout from Website");
			Thread.sleep(5000);
			
		//doubleClick	
			login.enterUsername(property.getProperty("username"));
			//Thread.sleep(5000);
			//action.wait();
			action.doubleClick().build().perform();
			Thread.sleep(4000);
		
		//LinkText	
			wd.findElement(By.linkText("Forgot login info?")).click();
			System.out.println("Step9:-> Here we used linkText to check forgotten login info!");
	
	}

}
