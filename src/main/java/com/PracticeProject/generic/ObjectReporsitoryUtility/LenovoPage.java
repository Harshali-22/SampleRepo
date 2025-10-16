package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LenovoPage {

	WebDriver driver;
	public LenovoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//p[text()='Laptops']")
	private WebElement laptopLink;
	
	@FindBy (xpath="//span[text()='ThinkPad']")
	private WebElement thinkpadLink;
	
	@FindBy (xpath="//a[text()='Sales Terms and Conditions']")
	private WebElement termsNConditionsLink;
	
	@FindBy (xpath="//a[text()='Contact Us']")
	private WebElement contactUsLink;
	
	public WebElement getLaptopLink() {
		return laptopLink;
	}

	public WebElement getThinkpadLink() {
		return thinkpadLink;
	}

	public WebElement getTermsNConditionsLink() {
		return termsNConditionsLink;
	}

	public WebElement getContactUsLink() {
		return contactUsLink;
	}
}
