package com.ParabankObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	WebDriver driver;
	public Homepage(WebDriver driver) {
		 this.driver=driver;
	PageFactory.initElements(driver, this);
		
	}
	/*clicking on the register tab*/
	@FindBy(xpath="//a[text()='Register']")
    private WebElement registerTab;
	
	public WebElement getRegisterTab() {
		return registerTab;
	}
	
	
	@FindBy(id="customer.firstName")
	private WebElement FirstNameField;
	
	public WebElement getFirstNameField() {
		return FirstNameField;
	}
	
	@FindBy(id="customer.lastName")
	private WebElement LastNameField;
	
	public WebElement getLastNameField() {
		return LastNameField;
	}
	
	@FindBy(id="customer.address.street")
	private WebElement AdressField;
	
	public WebElement getAdressField() {
		return AdressField;
	}
	
	@FindBy(id="customer.address.city")
	private WebElement cityFiled;
	
	public WebElement getCityFiled() {
		return cityFiled;
	}
	
	@FindBy(id="customer.address.state")
	private WebElement stateField;
	
	public WebElement getStateField() {
		return stateField;
	}
	
	@FindBy(id="customer.address.zipCode")
	private WebElement zipcodeField;
	
	public WebElement getZipcodeField() {
		return zipcodeField;
	}
	
	@FindBy(id="customer.phoneNumber")
	private WebElement phoneTab;
	
	public WebElement getPhoneTab() {
		return phoneTab;
	}
	
	@FindBy(id="customer.ssn")
	private WebElement ssnTab;
	
	
	public WebElement getSsnTab() {
		return ssnTab;
	}
	
	@FindBy(id="customer.username")
	private WebElement usernameField;
	
	
	public WebElement getUsernameField() {
		return usernameField;
	}
	
	@FindBy(id="customer.password")
	private WebElement passwordField;
	
	
	public WebElement getPasswordField() {
		return passwordField;
	}
	
	
	@FindBy(id="repeatedPassword")
	private WebElement confirmField;
	
	
	public WebElement getConfirmField() {
		return confirmField;
	}
	
	
	@FindBy(xpath="//input[@value='Register']")
	private WebElement RT;
	
	public WebElement getRT() {
		return RT;
	}
	
	
	@FindBy(xpath="//input[@name='username']")
	private WebElement usertab;
	
	public WebElement getUsertab() {
		return usertab;
	}
	
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement passwodTab;
	
	public WebElement getPasswodTab() {
		return passwodTab;
	}
	
	@FindBy(xpath="//input[@value='Log In']")
	private WebElement LoginButton;
	
	public WebElement getLoginButton() {
		return LoginButton;
	}
	
	
	
	
	
	
	
	
	
	

}
