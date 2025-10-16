package com.PracticeProject.generic.baseClassUtility;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.xml.XmlTest;

import com.PracticeProject.generic.databaseUtility.DatabaseUtility;
import com.PracticeProject.generic.fileUtility.FileUtility;
import com.PracticeProject.generic.webDriverUtility.UtilityClassObject;

public class BaseClass {
	
	DatabaseUtility dbLib=new DatabaseUtility();
	FileUtility fLib=new FileUtility();
	WebDriver driver;
	
	@BeforeSuite
	public void configBS() throws SQLException, IOException {
		dbLib.getDbConnection();
	}
	
	@BeforeClass
	public void configBC(XmlTest xtest) throws IOException {
		String browser=System.getProperty("browser");
		if(browser==null) {
			browser=xtest.getParameter(browser);
			if(browser==null) {
				browser=fLib.getDataFromProperties("Browser");
			}
		}
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else {driver=new ChromeDriver();}
		
		UtilityClassObject.setDriver(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	@AfterClass
	public void configAC() {
		driver.quit();
	}
	
	@AfterSuite
	public void configAS() {
		dbLib.closeDbConnection();
	}

}
