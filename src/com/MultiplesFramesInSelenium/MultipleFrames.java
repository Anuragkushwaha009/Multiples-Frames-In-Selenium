package com.MultiplesFramesInSelenium;


import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.Test;

import com.Utilites.Helper;

import library.Reusability;

public class MultipleFrames {
	public WebDriver driver;
	@Test
	public void Frames() throws  Exception {
		driver=Helper.startBrowser("Chrome");
		driver.navigate().to("file:///C:/Frames/Frames.html");
		
		Reusability.capturesscreenshot(driver, "1. Launch the Application.");
		
		int totalframes = driver.findElements(By.tagName("iframe")).size();
		System.out.println("number of frames: "+totalframes);
		
		driver.switchTo().frame("EasyCalclations");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("");
		
		driver.findElement(By.id("log_password")).sendKeys("");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturesscreenshot(driver, "2. Launch the Application.");
		
		driver.navigate().to("file:///C:/Frames/Frames.html");
		Thread.sleep(5000);
		driver.findElement(By.xpath("/html/body/a")).click();
		
		driver.navigate().to("https://www.selenium.dev/");
		driver.findElement(By.xpath("//span[normalize-space()='Documentation']")).click();
		Thread.sleep(5000);
		driver.navigate().to("file:///C:/Frames/Frames.html");
		
		driver.switchTo().frame("PracticeAutomation");
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.xpath("/html/body")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();

		Reusability.capturesscreenshot(driver, "3. Close Application.");
		
		driver.quit();
		
	}
	

}
