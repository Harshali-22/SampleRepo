package com.PracticeProject.createOrderinDemoTest;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.PracticeProject.generic.ObjectReporsitoryUtility.DemowsHomePage;
import com.PracticeProject.generic.ObjectReporsitoryUtility.DemowsRegistrationPage;
import com.PracticeProject.generic.ObjectReporsitoryUtility.DemowsShoppingCartPage;
import com.PracticeProject.generic.baseClassUtility.BaseClass;
import com.PracticeProject.generic.fileUtility.ExcelUtility;
import com.PracticeProject.generic.fileUtility.FileUtility;
import com.PracticeProject.generic.webDriverUtility.JavaUtility;
import com.PracticeProject.generic.webDriverUtility.UtilityClassObject;
import com.PracticeProject.generic.webDriverUtility.WebDriverUtility;

@Listeners(com.PracticeProject.generic.listenerUtility.ListenerImplementation.class)
public class DemoOrderTest extends BaseClass {

	WebDriver driver;
	FileUtility fLib=new FileUtility();
	ExcelUtility eLib=new ExcelUtility();
	JavaUtility jLib=new JavaUtility();
	WebDriverUtility wLib=new WebDriverUtility();
	@Test
	public void orderTest() throws IOException, InterruptedException {
		
		driver=UtilityClassObject.getDriver();
		String url=fLib.getDataFromProperties("demowsUrl");
		driver.get(url);
		DemowsHomePage dhp=new DemowsHomePage(driver);
		DemowsRegistrationPage drp=new DemowsRegistrationPage(driver);
		DemowsShoppingCartPage dsp=new DemowsShoppingCartPage(driver);
		int randomInt=jLib.generateRandomNum();
		
		dhp.getRegisterLink().click();
		drp.getfGenderRadioBtn().click();
		drp.getFirstNameEdt().sendKeys(eLib.getDataFromExcel("demows", 1, 1));
		drp.getLastNameEdt().sendKeys(eLib.getDataFromExcel("demows", 2, 1));
		drp.getEmailEdt().sendKeys(randomInt+eLib.getDataFromExcel("demows", 3, 1));
		drp.getPasswordEdt().sendKeys(eLib.getDataFromExcel("demows", 4, 1));
		drp.getConfirmPasswordEdt().sendKeys(eLib.getDataFromExcel("demows", 5, 1));
		drp.getRegisterBtn().click();
		dhp.getSearchEdt().sendKeys("laptop");
		dhp.getSearchBtn().click();
		dhp.getAddToCartBtn().click();
		Thread.sleep(2000);
		wLib.scrollToElement(driver, dhp.getShoppingCartLink());
		dhp.getShoppingCartLink().click();
		
		wLib.selectByVisibleText(dsp.getCountryDD(), "India");
		dsp.getTermsCheckBox().click();
		dsp.getCheckoutBtn().click();
		wLib.selectByVisibleText(dsp.getBillingCountryDD(), "India");
		dsp.getCityEdt().sendKeys(eLib.getDataFromExcel("demows", 6, 1));
		dsp.getAddress1Edt().sendKeys(eLib.getDataFromExcel("demows", 7, 1));
		dsp.getZipCodeEdt().sendKeys(eLib.getDataFromExcel("demows", 8, 1));
		dsp.getPhoneNumEdt().sendKeys(eLib.getDataFromExcel("demows", 9, 1));
		dsp.checkout();
		System.out.println("Done");
		
	}
	
	
}
