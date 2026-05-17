package com.popupnotificationandshadowdam;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class HandlingShadowDom {

	public static void HandlingShadowDomDemo() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/handling-shadow-dom/");

		String text = driver.findElement(By.xpath("//div[@id=\"host\"]")).getShadowRoot()
				.findElement(By.cssSelector("span[title=\"Test\"]")).getText();
		System.out.println(text);

		String text1 = driver.findElement(By.xpath("//span[text()=\"I'm not in the shadow DOM\"]")).getText();
		System.out.println(text1);

		String text2 = driver.findElement(By.xpath("//div[@id=\"host2\"]")).getShadowRoot()
				.findElement(By.cssSelector("span[title=\"closed\"]")).getText();
		System.out.println(text2);

	}

	public static void main(String[] args) {

		HandlingShadowDomDemo();
	}
}
