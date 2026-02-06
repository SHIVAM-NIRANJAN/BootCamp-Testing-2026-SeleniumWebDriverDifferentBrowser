package com.coforge.TestNG;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class BrowserTestDemo {
	
	@Test
	public void ChromeTest() {
		ChromeDriver Driver = new ChromeDriver();
		Driver.get("https://www.selenium.dev/downloads/");
		Driver.manage().window().maximize();
		Driver.quit();

	}
	@Test
	
   public void EdgeTest() {
	   EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.hollandandbarrett.com/");
		driver.manage().window().maximize();
		driver.quit();
		
	}
	@Test

    public void Firefox() {
    	FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.google.com/");
    	driver.manage().window().maximize();
		driver.quit();
	
}
	
	

	

}
