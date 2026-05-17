package com.windowsframepopupsalert;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Windowshandle {

	public static void WindowsHandlesDemo() {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://helloskillio.com/multiple-window-handling-assignmen");
		driver.findElement(By.xpath("//button[@onclick=\"openAllWindows()\"]")).click();
		// String currentWindow = driver.getWindowHandle();
		// System.out.println(currentWindow);

		String s = driver.getCurrentUrl();
		System.out.println(s);
		Set<String> allWindows = driver.getWindowHandles();

		for (String handle : allWindows) {

			String title = driver.switchTo().window(handle).getTitle();

			if (title.contains("Second")) {
				driver.findElement(By.xpath("//button[@onclick=\"clickMe()\"]")).click();
				break;
			}

		}
	}

	public static void main(String[] args) {

		WindowsHandlesDemo();
	}
}
