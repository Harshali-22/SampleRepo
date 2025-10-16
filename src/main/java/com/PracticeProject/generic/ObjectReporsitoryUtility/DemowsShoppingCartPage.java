package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemowsShoppingCartPage {

	WebDriver driver;
	public DemowsShoppingCartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy (id="CountryId")
	private WebElement countryDD;
	
	@FindBy (id="termsofservice")
	private WebElement termsCheckBox;
	
	@FindBy (id="checkout")
	private WebElement checkoutBtn;
	
	@FindBy (id="BillingNewAddress_CountryId")
	private WebElement billingCountryDD;
	
	@FindBy (id="BillingNewAddress_City")
	private WebElement cityEdt;
	
	@FindBy (id="BillingNewAddress_Address1")
	private WebElement address1Edt;
	
	@FindBy (id="BillingNewAddress_ZipPostalCode")
	private WebElement zipCodeEdt;
	
	@FindBy (id="BillingNewAddress_PhoneNumber")
	private WebElement phoneNumEdt;
	
	@FindBy (xpath="//div[@id='billing-buttons-container']//input[@title='Continue']")
	private WebElement continueBtn;
	
	@FindBy (xpath="//input[@onclick='Shipping.save()']")
	private WebElement continueBtn2;
	
	@FindBy (xpath="//input[@onclick='ShippingMethod.save()']")
	private WebElement continueBtn3;
	
	@FindBy (xpath="//input[@onclick='PaymentMethod.save()']")
	private WebElement continueBtn4;
	
	@FindBy (xpath="//input[@onclick='PaymentInfo.save()']")
	private WebElement continueBtn5;
	
	@FindBy (xpath="//input[@onclick='ConfirmOrder.save()']")
	private WebElement confirmBtn;
	
	@FindBy (xpath="//ul[@class='details']/li")
	private WebElement orderId;
	
	public void checkout() {
		getContinueBtn().click();
		getContinueBtn2().click();
		getContinueBtn3().click();
		getContinueBtn4().click();
		getContinueBtn5().click();
		getConfirmBtn().click();
		
	}
	
	public WebElement getContinueBtn2() {
		return continueBtn2;
	}

	public WebElement getContinueBtn3() {
		return continueBtn3;
	}

	public WebElement getContinueBtn4() {
		return continueBtn4;
	}

	public WebElement getContinueBtn5() {
		return continueBtn5;
	}

	public WebElement getConfirmBtn() {
		return confirmBtn;
	}

	public WebElement getOrderId() {
		return orderId;
	}

	public WebElement getCountryDD() {
		return countryDD;
	}

	public WebElement getTermsCheckBox() {
		return termsCheckBox;
	}

	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}

	public WebElement getBillingCountryDD() {
		return billingCountryDD;
	}

	public WebElement getCityEdt() {
		return cityEdt;
	}

	public WebElement getAddress1Edt() {
		return address1Edt;
	}

	public WebElement getZipCodeEdt() {
		return zipCodeEdt;
	}

	public WebElement getPhoneNumEdt() {
		return phoneNumEdt;
	}

	public WebElement getContinueBtn() {
		return continueBtn;
	}             
	
}
