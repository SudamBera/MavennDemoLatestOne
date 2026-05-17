package com.waitdemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ImplicitWaitDemo {

	public static void main(String[] args) {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/implicit-wait-demo-assignment/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.findElement(By.xpath("//input[@id=\"name\"]")).sendKeys("Sudam");
		driver.findElement(By.xpath("//button[@id=\"submit-btn\"]")).click();//  here the submit button isn't clicked because button not click able

	}
}
