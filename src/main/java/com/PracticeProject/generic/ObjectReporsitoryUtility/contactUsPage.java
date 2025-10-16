package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactUsPage {

	WebDriver driver;
	public contactUsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//div[@class='cu-s1-tile-cont']//div[text()='Quick Self-help']")
	private WebElement quickSelfHelpLink;
	
	@FindBy (xpath="//div[@class='cu-s1-c1 quick-self-help sec1-display']//div[text()='ESCALATE']")
	private WebElement escalateBtn;
	
	@FindBy (xpath="//div[text()='Enter Serial Number or IMEI']")
	private WebElement imeiEdt;
	
	@FindBy (xpath="//span[text()='Next']")
	private WebElement nextBtn;
	
	@FindBy (xpath="//div[@class='eticket-form-item-error']")
	private WebElement errorMsg;
	
	public WebElement getQuickSelfHelpLink() {
		return quickSelfHelpLink;
	}

	public WebElement getEscalateBtn() {
		return escalateBtn;
	}

	public WebElement getImeiEdt() {
		return imeiEdt;
	}

	public WebElement getNextBtn() {
		return nextBtn;
	}

	public WebElement getErrorMsg() {
		return errorMsg;
	}
}
