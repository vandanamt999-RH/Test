package com.ParabankObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Accountpage {
	
	WebDriver driver;
	public Accountpage(WebDriver driver) {
		 this.driver=driver;
	PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//a[text()='Open New Account']")
	private WebElement NewAccountTab;
	
	public WebElement getNewAccountTab() {
		return NewAccountTab;
	}
	
	@FindBy(xpath="//a[text()='Transfer Funds']")
	private WebElement TransferTab;
	
	public WebElement getTransferTab() {
		return TransferTab;
	}
	
	@FindBy(xpath="Bill Pay")
	private WebElement BillTab;
	
	public WebElement getBillTab() {
		return BillTab;
	}

}
