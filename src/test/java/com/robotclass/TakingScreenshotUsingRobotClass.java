package com.robotclass;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.openqa.selenium.firefox.FirefoxDriver;

public class TakingScreenshotUsingRobotClass {

	public static void ScreenshotUsingRobotClass() throws AWTException, IOException {

		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com/");
	
		driver.manage().window().maximize();
			Robot robo = new Robot();
		Rectangle react = new Rectangle();
		react.width = 1920;
		react.height = 1080;
		BufferedImage img = robo.createScreenCapture(react);

		ImageIO.write(img, "png", new File("ScrrenshotUsingRobotClass"));

	}

	public static void main(String[] args) throws AWTException, IOException {
		ScreenshotUsingRobotClass();
	}
}
