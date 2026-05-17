package com.windowsframepopupsalert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AlertHandle {
	
	public static void AlertHandleDemo() {
		
		
		 FirefoxDriver  driver = new FirefoxDriver();
		 
		 driver.get("https://helloskillio.com/pro");
		
		 driver.findElement(By.xpath("//button[@class=\"card-btn two bold-font\"]")).click();
		 Alert alert = driver.switchTo().alert();
		 
		 alert.sendKeys("Sudam");
		 alert.accept();
		 
		 Alert alert1 = driver.switchTo().alert();
		alert1.sendKeys("13");
		 
		 alert1.accept();
		 
		 String text = driver.findElement(By.xpath("//p[@style=\"color: black;\"]")).getText();
		 
		  System.out.println(text);
	}
	
	public static void main(String[] args) {
		
		AlertHandleDemo();
		
	}
}
