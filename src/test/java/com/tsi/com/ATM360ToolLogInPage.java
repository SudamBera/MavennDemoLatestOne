package com.tsi.com;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ATM360ToolLogInPage {

	
	 public static void main(String[] args) throws InterruptedException {
		
		 ChromeDriver driver  = new ChromeDriver();
		 driver.get("https://atm360.tsiplc.in/");
		 driver.manage().window().maximize();
			
		
	
		 
		 driver.findElement(By.id(":r0:")).sendKeys("sudam.bera@tsiplc.com");
		 driver.findElement(By.id(":r1:")).sendKeys("tsi@1111");
		 
		 Thread.sleep(3000);
		 driver.findElement(By.className("MuiButtonBase-root MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeMedium MuiButton-containedSizeMedium MuiButton-colorPrimary MuiButton-root MuiButton-contained MuiButton-containedPrimary MuiButton-sizeMedium MuiButton-containedSizeMedium MuiButton-colorPrimary btn btn-primary w-100 css-1hw9j7s")).click();
		  
	}
}
