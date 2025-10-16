package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EyeCarePage {

	WebDriver driver;	
	public EyeCarePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//span[contains(text(),'Depuffing')]")
	private WebElement dePuffingCckbox;
	
	@FindBy (xpath="//span[contains(text(),'Hydrating')]")
	private WebElement hydratingCckbox;
	
	@FindBy (id="desktop-sort-select-featured")
	private WebElement sortByDD;
	
	@FindBy (xpath="//div[@class='product-card']//button[@type='submit']")
	private WebElement firstProdATCBtn;
	
	@FindBy (xpath="//span[contains(text(),'View my bag')]")
	private WebElement viewMyBagBtn;
	
	public WebElement getViewMyBagBtn() {
		return viewMyBagBtn;
	}

	public WebElement getDePuffingCckbox() {
		return dePuffingCckbox;
	}

	public WebElement getHydratingCckbox() {
		return hydratingCckbox;
	}

	public WebElement getSortByDD() {
		return sortByDD;
	}

	public WebElement getfirstProdATCBtn() {
		return firstProdATCBtn;
	}
}
