package com.PracticeProject.generic.webDriverUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.PracticeProject.generic.fileUtility.FileUtility;

public class WebDriverUtility {

	public void launchApp(WebDriver driver,String key) throws IOException {
		FileUtility fLib=new FileUtility();
		String url=fLib.getDataFromProperties(key);
		driver.get(url);
	}
	
	public void moveTo(WebDriver driver, WebElement element) {
		Actions action=new Actions(driver);
		action.moveToElement(element).build().perform();
	}
	public void selectByVisibleText(WebElement ddElement,String visibleText) {
		Select sel=new Select(ddElement);
		sel.selectByVisibleText(visibleText);
	}
	public void selectByValue(WebElement ddElement,String value) {
		Select sel=new Select(ddElement);
		sel.selectByValue(value);
	}
	public void explicitlyWait(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void scrollToElement(WebDriver driver,WebElement element) {
		Actions action=new Actions(driver);
		action.scrollToElement(element).build().perform();
	}
	public void scrollByAmount(WebDriver driver,int x,int y) {
		Actions action=new Actions(driver);
		action.scrollByAmount(x,y).build().perform();
	}
}
