package com.coforge.BrowserDemo;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeBrowserTest {

	public static void main(String[] args) {
		ChromeDriver Driver = new ChromeDriver();
		Driver.get("https://www.selenium.dev/downloads/");
		Driver.manage().window().maximize();
		Driver.quit();

	}

}
