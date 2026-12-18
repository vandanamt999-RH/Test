package com.ParabankgenericUtility;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.ListnerUtility.Listnerclass;
import com.ParabankFileUtility.ExcelUtility;
import com.ParabankFileUtility.PropertiesFile;
import com.ParabankObjectRepository.Accountpage;
import com.ParabankObjectRepository.Homepage;
import com.ParabankObjectRepository.NewAcoountPage;
import com.ParabankObjectRepository.TransferFundPage;
import com.parabankwebdriverUtility.webdriverutility;

public class BaseClass {
	
	public static TakesScreenshot sdriver;
	public webdriverutility wbu;
	public WebDriver driver;
	public String url;
	public Homepage HP;
	public ExcelUtility EU;
	public Accountpage AP;
	public NewAcoountPage NewAcc;
	public TransferFundPage TFP;
    public Listnerclass LC;
	
	@BeforeClass
	public void Browser() throws Throwable {
		
		PropertiesFile p = new PropertiesFile();

		String browser = p.readDataFromPropertyFile("browser");
		url = p.readDataFromPropertyFile("url");
		
		if(browser.equals("Chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(browser.equals("edge")) {
			driver=new EdgeDriver();
			}
			else{
				driver=new ChromeDriver();
			}
		
		  wbu  =  new webdriverutility();
		  wbu.NavigateToApplication(driver, url);
		  wbu.maximizeWindow(driver);
		HP = new Homepage(driver);
	    EU =new	ExcelUtility();
	  AP=  new Accountpage(driver);
	 NewAcc= new NewAcoountPage(driver);
	TFP =new TransferFundPage(driver);
	LC=new Listnerclass();
		
	}	
//		@AfterClass
//		public void CloseBrowser() {
//		    driver.quit();
//		}
		
	}


