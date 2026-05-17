package com.ipsy.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ipsy_tc_1 {

	@Test
	public  void loginpage() throws InterruptedException
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://www.ipsy.com/");
		driver.findElement(By.xpath("//button[(text()='Log In')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("abc@gmail.com");
		Thread.sleep(3000);
		//driver.findElement(By.xpath("//button[text()='Continue']")).click();
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/main/section/div/div/div/div[1]/div/form/div[4]/button")).click();
		driver.findElement(By.linkText("Edit")).click();
		driver.findElement(By.id("username")).clear();
		driver.findElement(By.id("username")).sendKeys("padma.narayanasamy.19@gmail.com");
		Thread.sleep(3000);
		driver.close();
	//	return();
	}
}
