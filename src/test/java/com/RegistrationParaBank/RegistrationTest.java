package com.RegistrationParaBank;

import org.testng.annotations.Test;

import com.ParabankgenericUtility.BaseClass;

public class RegistrationTest  extends BaseClass {
	  
	@Test
	 public void Login() throws Throwable {
	  wbu.NavigateToApplication(driver, url);
	  HP.getRegisterTab().click();
	  
	String Name  =EU.getDataFromExcel("Bank", 1, 0);
	  HP.getFirstNameField().sendKeys(Name);
	  String Last  =EU.getDataFromExcel("Bank", 1, 1);  
	  HP.getLastNameField().sendKeys(Last);
	  
	  String adress  =EU.getDataFromExcel("Bank", 1, 2);  
	  HP.getAdressField().sendKeys(adress);
	  
	  String city  =EU.getDataFromExcel("Bank", 1, 3);  
	  HP.getCityFiled().sendKeys(city);
	  
	  String state  =EU.getDataFromExcel("Bank", 1, 4);  
	  HP.getStateField().sendKeys(state);
	  
	  
	  String zipcode  =EU.getDataFromExcel("Bank", 1, 5);  
	  HP.getZipcodeField().sendKeys(zipcode);
	  
	  String Phone  =EU.getDataFromExcel("Bank", 1, 6);  
	  HP.getPhoneTab().sendKeys(Phone);
	  
	  String SSN  =EU.getDataFromExcel("Bank", 5, 0);  
	  HP.getSsnTab().sendKeys(SSN);
	  
	  String userName  =EU.getDataFromExcel("Bank", 5, 1);  
	  HP.getUsernameField().sendKeys(userName);
	  
	  String password  =EU.getDataFromExcel("Bank", 5, 2);  
	  HP.getPasswordField().sendKeys(password);
	  
	  String Confirm  =EU.getDataFromExcel("Bank", 5, 3);  
	  HP.getConfirmField().sendKeys(Confirm);
	  
	  HP.getRT().click();
	  
	  
	  
	  
	  

}
}
