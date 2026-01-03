package com.crm.VeCare.GenericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
/**
 * 
 */
public class SeleniumUtility {
	/**
	 * 
	 * @param driver
	 */
	public void maximizeBrowser(WebDriver driver) {
		driver.manage().window().maximize();
		
	}
	/**
	 * 
	 * @param driver
	 */
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	/**
	 * 
	 * @param driver
	 * @param URL
	 */
	public void navToApp(WebDriver driver,String u) {
		driver.get(u);
	}
	/**
	 * 
	 * @param driver
	 * @param address
	 */
	public void mouseHover(WebDriver driver,WebElement address) {
		Actions a=new Actions(driver);
		a.moveToElement(address).perform();
	}
	/**
	 * 
	 * @param driver
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	
	public void selectbyVisibletext(WebElement address,String text) {
		Select s=new Select(address);
		s.selectByVisibleText(text);
	}

}
