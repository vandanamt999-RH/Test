package com.ParabankObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TransferFundPage {
	
	WebDriver driver;
	public TransferFundPage(WebDriver driver) {
		 this.driver=driver;
	PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//input[@id='amount']")
	private WebElement amountTab;
	
	public WebElement getAmountTab() {
		return amountTab;
	}
	
	@FindBy(xpath="//input[@value='Transfer']")
	private WebElement TranTab;
	
	public WebElement getTranTab() {
		return TranTab;
	}
}
