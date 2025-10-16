package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemowsHomePage {
	
	WebDriver driver;
	public DemowsHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy (linkText="Register")
	private WebElement registerLink;
	
	@FindBy (id="small-searchterms")
	private WebElement searchEdt;
	
	@FindBy (xpath="//input[@value='Search']")
	private WebElement searchBtn;
	
	@FindBy (xpath="//div[@class='item-box']//input")
	private WebElement addToCartBtn;
	
	@FindBy (xpath="//span[text()='Shopping cart']")
	private WebElement shoppingCartLink;
	
	public WebElement getShoppingCartLink() {
		return shoppingCartLink;
	}

	public WebElement getAddToCartBtn() {
		return addToCartBtn;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

	public WebElement getSearchEdt() {
		return searchEdt;
	}

	public WebElement getRegisterLink() {
		return registerLink;
	}
	
	
	
}
