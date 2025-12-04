package testcases;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utilities.ReadXLSdata;
import base.Basetest;

public class TestCase extends Basetest{
	
	@Test(dataProviderClass= ReadXLSdata.class,dataProvider="bvtdata")
	public static void MyFirstTestCase(String username, String password) throws InterruptedException {
		
		driver.findElement(By.linkText(loc.getProperty("signin_link"))).click();
		Thread.sleep(4000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath(loc.getProperty("email_field"))).sendKeys(username);
		Thread.sleep(4000);
		driver.findElement(By.id(loc.getProperty("next_button"))).click();
		Thread.sleep(4000);
		driver.findElement(By.id(loc.getProperty("password"))).sendKeys(password);
		driver.findElement(By.xpath(loc.getProperty("submit_button"))).click();
		Thread.sleep(4000);
	}
	

}
