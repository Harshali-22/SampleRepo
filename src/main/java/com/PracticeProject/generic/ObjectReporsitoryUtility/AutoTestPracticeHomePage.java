package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AutoTestPracticeHomePage {

	public WebElement getLenevoLink() {
		return lenevoLink;
	}

	WebDriver driver;
	public AutoTestPracticeHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (id="lenovo")
	private WebElement lenevoLink;
}
