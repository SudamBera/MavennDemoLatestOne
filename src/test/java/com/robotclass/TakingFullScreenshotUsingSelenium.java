package com.robotclass;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.firefox.FirefoxDriver;



public class TakingFullScreenshotUsingSelenium {

	
	public static void FullScreenshotUsingSelenium() throws IOException {
		
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com/");
	
		driver.manage().window().maximize();
		 
		File src = driver.getFullPageScreenshotAs(OutputType.FILE);
	
		 FileUtils.copyFile(src, new File("FullPageScreenshotUsingSelenium"));
		}
	
	 public static void main(String[] args) throws IOException {
		
		 FullScreenshotUsingSelenium();
	}
	}




