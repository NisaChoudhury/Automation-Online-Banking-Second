package com.manage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
	static WebDriver driver;
	public static WebDriver getBrowser(String browserName) {
		
		if (browserName.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		if (browserName.equalsIgnoreCase("Safari")) {
			driver = new SafariDriver();
		}
		if (browserName.equalsIgnoreCase("IE")) {
			driver = new InternetExplorerDriver();
		}
		if (browserName.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		return driver;
	}
}
