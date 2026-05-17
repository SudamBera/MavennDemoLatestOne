package com.waitdemo;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.service.DriverFinder;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import groovyjarjarantlr4.v4.runtime.tree.xpath.XPath;

public class ExplicitWaitDemo {
	public static void main(String[] args) {

		FirefoxDriver driver = new FirefoxDriver();
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(60));
		wait.pollingEvery(Duration.ofSeconds(1));
		wait.ignoring(ElementClickInterceptedException.class, NoSuchElementException.class);
		wait.withMessage("hahaha time out ho gya");
		driver.get("https://helloskillio.com/implicit-wait-demo-assignment/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id=\"name\"]")).sendKeys("Sudam");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id=\"submit-btn\"]")));
		driver.findElement(By.xpath("//button[@id=\"submit-btn\"]")).click();
		String message = driver.findElement(By.xpath("//p[@id=\"message1\"]")).getText();

		System.out.println("Message is: " + message);
	}

}
