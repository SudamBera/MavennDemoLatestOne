package com.tsi.com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GoibiboLogInPageDemo {
	
	 public static void main(String[] args) throws InterruptedException {
		WebDriver d;
		 
		 // ChromeDriver driver = new ChromeDriver();
		  
	 FirefoxDriver driver = new FirefoxDriver();		  
		  driver.get("https://www.goibibo.com/");
		  
		  driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/div[2]/span")).click();
		  Thread.sleep(3000);
		 
		  driver.findElement(By.xpath("/html/body/div/div[2]/p")).click();
		  
		  driver.findElement(By.xpath("(/html/body/div/div[3]/div/div/div/div/div/div[2]/div/div/label/input)[1]")).click();
		
		  
		 // driver.findElement(By.id("deny")).click();
		  
		  
		
		  
	}

}
