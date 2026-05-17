package com.robotclass;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.openqa.selenium.firefox.FirefoxDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

public class TakingScreenshotUsingAshot {

	public static void ScreenshotUsingAshot() throws IOException {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		 driver.get("https://www.myntra.com");
		
		 
		 driver.manage().window().maximize();
		Screenshot sc = new AShot()
		  .shootingStrategy(ShootingStrategies.viewportPasting(100))
		  .takeScreenshot(driver);

		BufferedImage img = sc.getImage();
		
		 ImageIO.write(img, "png", new File("ScreenshotUsingAshot"));
	}
	
	 public static void main(String[] args) throws IOException {
		
		 ScreenshotUsingAshot();
	}
	
}
