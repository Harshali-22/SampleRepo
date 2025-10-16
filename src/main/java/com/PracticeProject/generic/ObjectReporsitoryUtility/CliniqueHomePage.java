package com.PracticeProject.generic.ObjectReporsitoryUtility;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.PracticeProject.generic.webDriverUtility.UtilityClassObject;

public class CliniqueHomePage {

	WebDriver driver;
	public CliniqueHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//div[@class='gnav-desktop-nav-item']/a[contains(text(),'Skincare')]")
	private WebElement skincareLink;
	
	public WebElement getSkincareLink() {
		return skincareLink;
	}	
	@FindBy (xpath="//a[@title='Eye care']")
	private WebElement eyeCareLink;
	
	@FindBy (xpath="//a[@title='Lip care']")
	private WebElement lipCareLink;
	
	@FindBy (xpath="//a[@title='Hand & Body Care']")
	private WebElement handAndBodyCareLink;
	  
	  
	  
    
  
	
	public WebElement getHandAndBodyCareLink() {
		return handAndBodyCareLink;
	}

	public WebElement getLipCareLink() {
		return lipCareLink;
	}

	@FindBy (xpath="//span[contains(text(),'Benefit')]")
	private WebElement benefitLink;
	
//	private List<WebElement> skinCareList=driver.findElements(By.xpath("//button[@id='Skincare']/ancestor::div[contains(@class,'level-2-content-group')]/descendant::a"));
	
	public WebElement getEyeCareLink() {
		return eyeCareLink;
	}

	public WebElement getBenefitLink() {
		return benefitLink;
	}

//	public List<WebElement> getSkinCareList() {
//		return skinCareList;
//	}
}