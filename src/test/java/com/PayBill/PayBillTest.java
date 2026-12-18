package com.PayBill;

import org.testng.annotations.Test;

import com.ParabankgenericUtility.BaseClass;

public class PayBillTest extends BaseClass {
	
	@Test
	public void Bill() throws Throwable {
		wbu.NavigateToApplication(driver, url);
		  HP.getRegisterTab().click();
		  
		  
		  String US  =EU.getDataFromExcel("Bank", 5, 1);  
		  HP.getUsertab().sendKeys(US);
		  
		  String PS  =EU.getDataFromExcel("Bank", 5, 2);  
		  HP.getPasswodTab().sendKeys(PS);
		  
		  HP.getLoginButton().click();
		  
		  AP.getBillTab().click();
		  
	}

}
