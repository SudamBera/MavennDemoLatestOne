package com.dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandling {

	public static void SingleDropDownHandling() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/dropdown-list-assignment/");
		WebElement element = driver.findElement(By.xpath("//select[@class=\"single-select\"]"));
		Select select = new Select(element);
		select.selectByIndex(5);
		select.selectByValue("Feb");
		
	}

	public static void multipleDropHandling() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/dropdown-list-assignment/");
		WebElement element = driver.findElement(By.xpath("//select[@class=\"multi-select\"]"));
		Select select = new Select(element);
		select.selectByIndex(1);
		select.selectByVisibleText("Core Java");

	}

	public static void main(String[] args) {
		SingleDropDownHandling();

	}
}
