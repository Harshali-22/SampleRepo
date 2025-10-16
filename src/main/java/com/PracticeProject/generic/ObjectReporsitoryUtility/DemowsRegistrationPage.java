package com.PracticeProject.generic.ObjectReporsitoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemowsRegistrationPage {
	WebDriver driver;
	public DemowsRegistrationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="gender-female")
	private WebElement fGenderRadioBtn;
	
	@FindBy (id="FirstName")
	private WebElement firstNameEdt;
	
	@FindBy (id="LastName")
	private WebElement lastNameEdt;
	
	@FindBy (id="Email")
	private WebElement emailEdt;
	
	@FindBy (id="Password")
	private WebElement passwordEdt;
	
	@FindBy (id="ConfirmPassword")
	private WebElement confirmPasswordEdt;
	
	@FindBy (id="register-button")
	private WebElement registerBtn;
	
	public WebElement getfGenderRadioBtn() {
		return fGenderRadioBtn;
	}

	public WebElement getFirstNameEdt() {
		return firstNameEdt;
	}

	public WebElement getLastNameEdt() {
		return lastNameEdt;
	}

	public WebElement getEmailEdt() {
		return emailEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getConfirmPasswordEdt() {
		return confirmPasswordEdt;
	}

	public WebElement getRegisterBtn() {
		return registerBtn;
	}

}
