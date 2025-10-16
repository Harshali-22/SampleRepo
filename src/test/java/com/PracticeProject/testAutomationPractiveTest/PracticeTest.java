package com.PracticeProject.testAutomationPractiveTest;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.PracticeProject.generic.ObjectReporsitoryUtility.AutoTestPracticeHomePage;
import com.PracticeProject.generic.ObjectReporsitoryUtility.LenovoPage;
import com.PracticeProject.generic.ObjectReporsitoryUtility.contactUsPage;
import com.PracticeProject.generic.baseClassUtility.BaseClass;
import com.PracticeProject.generic.fileUtility.FileUtility;
import com.PracticeProject.generic.webDriverUtility.JavaUtility;
import com.PracticeProject.generic.webDriverUtility.UtilityClassObject;
import com.PracticeProject.generic.webDriverUtility.WebDriverUtility;

@Listeners(com.PracticeProject.generic.listenerUtility.ListenerImplementation.class)
public class PracticeTest extends BaseClass{
	
	WebDriver driver;
	FileUtility fLib=new FileUtility();
	WebDriverUtility wLib=new WebDriverUtility();
	JavaUtility jLib=new JavaUtility();
	@Test
	public void practiceTest() throws IOException, InterruptedException {
		driver=UtilityClassObject.getDriver();
		String url=fLib.getDataFromProperties("testUrl");
		driver.get(url);
		AutoTestPracticeHomePage apHp=new AutoTestPracticeHomePage(driver);
		LenovoPage lp=new LenovoPage(driver);
		contactUsPage cp=new contactUsPage(driver);
		wLib.scrollToElement(driver, apHp.getLenevoLink());
		apHp.getLenevoLink().click();
		lp.getLaptopLink().click();
		wLib.scrollToElement(driver, lp.getTermsNConditionsLink());
		Thread.sleep(2000);
		lp.getContactUsLink().click();
		wLib.scrollToElement(driver, cp.getQuickSelfHelpLink());
		Thread.sleep(1000);
		cp.getQuickSelfHelpLink().click();
		cp.getEscalateBtn().click();
		int imeiNum=jLib.generateRandomNum();
		String num=Integer.toString(imeiNum);
		System.out.println(num);
		cp.getImeiEdt().sendKeys(num);
		cp.getNextBtn().click();
		String expErrorMsg=cp.getErrorMsg().getText();
		String actErrorMsg="Sorry, no products were found that match that query. For a global site wide search versus a product specific search please use the search bar at the top of the page instead";
		Assert.assertEquals(actErrorMsg, expErrorMsg);
		
	}
	

}
