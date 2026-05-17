package com.tsi.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Sample {

	
	 public static void main(String[] args) {
		 
		  FirefoxDriver driver = new FirefoxDriver();
		 
		 //ChromeDriver driver = new ChromeDriver();
		 
		  driver.get("https://www.myntra.com/");
		 driver.findElement(By.xpath("(//a[starts-with(@href,\"/shop/men\")])[1]")).click();
	}
}
	