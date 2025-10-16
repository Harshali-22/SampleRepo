package com.PracticeProject.cliniqueSkinCareTest;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.PracticeProject.generic.ObjectReporsitoryUtility.EyeCarePage;
import com.PracticeProject.generic.ObjectReporsitoryUtility.CliniqueHomePage;
import com.PracticeProject.generic.ObjectReporsitoryUtility.ShoppingCartPage;
import com.PracticeProject.generic.baseClassUtility.BaseClass;
import com.PracticeProject.generic.fileUtility.ExcelUtility;
import com.PracticeProject.generic.webDriverUtility.UtilityClassObject;
import com.PracticeProject.generic.webDriverUtility.WebDriverUtility;

@Listeners(com.PracticeProject.generic.listenerUtility.ListenerImplementation.class)
public class SkinCareTest extends BaseClass 
{
	
	WebDriverUtility wLib=new WebDriverUtility();
	ExcelUtility eLib=new ExcelUtility();
	WebDriver driver;
	
@Test
public void skinCareTest() throws IOException, InterruptedException {
	driver=UtilityClassObject.getDriver();
	CliniqueHomePage hpc=new CliniqueHomePage(driver);
	EyeCarePage ecp=new EyeCarePage(driver);
	ShoppingCartPage scp=new ShoppingCartPage(driver);
	wLib.launchApp(driver, "cliniqueUrl");
	wLib.moveTo(driver,hpc.getSkincareLink());
//	List<WebElement> skinCareList=hpc.getSkinCareList();
	List<WebElement> skinCareList=driver.findElements(By.xpath("//button[@id='Skincare']/ancestor::div[contains(@class,'level-2-content-group')]/descendant::a"));
	String data;
	int rowNum=0;
	for (WebElement list :skinCareList) {
		data=list.getText();
		System.out.println(data);
		eLib.setDataIntoExcel("skinCare",rowNum+1, 0,data);
		rowNum++;
		}
	wLib.scrollToElement(driver, hpc.getHandAndBodyCareLink());
	hpc.getEyeCareLink().click();
	hpc.getBenefitLink().click();
	ecp.getDePuffingCckbox().click();
	ecp.getHydratingCckbox().click();
	ecp.getSortByDD().click();
	wLib.selectByValue(ecp.getSortByDD(), "price_asc");
	wLib.scrollByAmount(driver, 0, 300);
	ecp.getfirstProdATCBtn().click();
	wLib.explicitlyWait(driver, ecp.getfirstProdATCBtn());
	Thread.sleep(2000);
	ecp.getViewMyBagBtn().click();
	scp.getCheckoutBtn().click();
	String actPageTitle=scp.getPagetitle().getText();
	System.out.println(actPageTitle);
	
	Assert.assertEquals(actPageTitle, "Checkout");
	
	}
	
}
