package com.ActionCaseStudy;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionsTestDemo {
	int linkCount;
	List<WebElement> list;
	List<WebElement> images;
	@Test
	public void actions() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.nopcommerce.com/en");
		
		WebElement ele = driver.findElement(By.xpath("//span[normalize-space()='Support & services']"));
		Actions act = new Actions(driver);
		act.moveToElement(ele).build().perform();
		
		list = driver.findElements(By.tagName("a"));
		System.out.println("Number of links: " + list.size());
		
		images = driver.findElements(By.tagName("img"));
		System.out.println("Number of images: " + images.size());
		
		for(int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getText());
		}
		Thread.sleep(1000);
		
		WebElement ele2 = driver.findElement(By.xpath("//span[normalize-space()='Training']"));
		ele2.click();
		
		System.out.println(driver.getCurrentUrl());
		
		
		
	}

}

