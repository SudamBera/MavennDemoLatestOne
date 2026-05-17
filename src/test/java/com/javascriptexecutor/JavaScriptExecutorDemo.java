package com.javascriptexecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class JavaScriptExecutorDemo {

	public static void ClickElementUsingJSE() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com");
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("document.querySelector(\"a[href='/shop/men']\").click();");

	}

	public static void SendkeysUsingJSE() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com");
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("document.querySelector(\"input[class='desktop-searchBar']\").value=\"levis\";");
	}

	public static void GetTextUsingJSE() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com");
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		String text = (String) jse
				.executeScript("return document.querySelector(\"a[data-group='beauty']\").textContent;");
		System.out.println(text);
	}

	public static void ScrollPageUsingJSE() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com");
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.scrollBy(5000,1000);");

	}

	public static void main(String[] args) {

		ScrollPageUsingJSE();
	}
}
