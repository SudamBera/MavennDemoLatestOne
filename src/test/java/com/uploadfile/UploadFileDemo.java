package com.uploadfile;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class UploadFileDemo {

	public static void UploadFileUsingSelenium() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/file-upload-assignment/");
		
		// driver.findElement(By.xpath("//input[@type=\"File\"]")).click();
		
		 driver.findElement(By.xpath("//input[@type=\"File\"]")).sendKeys("/Users/sudam.bera/Desktop/SBI(TSI) phase XVII ATMs  cash is more than 30000 in 100 and 200 Deno but Cash not dispensing- 28th Jan 2026.xlsx/");
	}
	
	 public static void main(String[] args) {
	 
		 UploadFileUsingSelenium();
	}
}
