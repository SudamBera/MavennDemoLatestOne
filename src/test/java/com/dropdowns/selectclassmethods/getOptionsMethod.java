package com.dropdowns.selectclassmethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class getOptionsMethod {

	
	public static void SingleDropDownHandling() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/dropdown-list-assignment/");
		WebElement monthsList = driver.findElement(By.xpath("//select[@class=\"single-select\"]"));
		Select select = new Select(monthsList);
		List<WebElement> months = select.getOptions();
		

		
		for (WebElement month : months) {
			
			System.out.println(month.getText());
		}
	}
	public static void main(String[] args) {
		
		SingleDropDownHandling();
	}
	
}
