package com.popupnotificationandshadowdam;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HandlingPopUP {

	public static void HandlingPopUp() {

		FirefoxOptions option = new FirefoxOptions();
		//ChromeOptions choption = new ChromeOptions();// for every browser option need to create
		option.addArguments("--disable-notifications");// to disable the notification

		option.addArguments("--incognito");// to open in incognito mode
		option.addArguments("--start-maximised", "incognito");
		FirefoxDriver driver = new FirefoxDriver(option);
		driver.get("URL");

	}
}
