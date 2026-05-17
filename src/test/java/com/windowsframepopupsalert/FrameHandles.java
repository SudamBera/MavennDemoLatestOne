package com.windowsframepopupsalert;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FrameHandles {
	private static void FrameHandleDemo() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/parent-windo");

		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@name=\"fname\"]")).sendKeys("Sudam");
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@name=\"lname\"]")).sendKeys("Bera");
		
		driver.switchTo().parentFrame();
		driver.findElement(By.xpath("//button[@onclick=\"m1()\"]")).click();

	}

	public static void main(String[] args) {

		FrameHandleDemo();
	}
}
