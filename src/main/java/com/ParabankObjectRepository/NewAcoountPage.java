package com.ParabankObjectRepository;

import java.awt.image.BaseMultiResolutionImage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ParabankgenericUtility.BaseClass;
import com.parabankwebdriverUtility.webdriverutility;



public class NewAcoountPage extends BaseClass {
	
	WebDriver driver;
	webdriverutility wbu = new webdriverutility();
	
	public NewAcoountPage(WebDriver driver) {
		 this.driver=driver;
	PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id = "type")
	private WebElement accountDropdown;
	
	public WebElement getAccountDropdown() {
		return accountDropdown;
	}
	
	public void selectAccountType(String accountType)
	{
	   getAccountDropdown().click();
	   
		wbu.handleDropdown(accountDropdown, accountType);
	}
	
	
	@FindBy(xpath="//input[@value='Open New Account']")
	private WebElement Tab;

	public WebElement getTab() {
		return Tab;
	}
	
	

}
