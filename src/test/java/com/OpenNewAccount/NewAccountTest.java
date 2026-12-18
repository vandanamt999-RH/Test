package com.OpenNewAccount;

import org.testng.annotations.Test;

import com.ParabankgenericUtility.BaseClass;

public class NewAccountTest extends BaseClass{
	@Test
	public  void NewAccount() throws Throwable {
		wbu.NavigateToApplication(driver, url);
		  HP.getRegisterTab().click();
		  
		  
		  String US  =EU.getDataFromExcel("Bank", 5, 1);  
		  HP.getUsertab().sendKeys(US);
		  
		  String PS  =EU.getDataFromExcel("Bank", 5, 2);  
		  HP.getPasswodTab().sendKeys(PS);
		  
		  HP.getLoginButton().click();
		  
		  
		  
		  
		  AP.getNewAccountTab().click();
		  
		  NewAcc.selectAccountType("SAVINGS");
		  
		  NewAcc.getTab().click();
		  
	}

}
