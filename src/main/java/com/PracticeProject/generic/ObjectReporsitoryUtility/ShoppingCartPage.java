package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {

	WebDriver driver;
	public ShoppingCartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy (xpath="(//div[@id='viewcart-buttons']//a[text()='Checkout'])[2]")
	private WebElement checkoutBtn;
	
	@FindBy (xpath="//h3[@class='checkout__subtitle']")
	private WebElement pagetitle;
	
	public WebElement getPagetitle() {
		return pagetitle;
	}



	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}
}
