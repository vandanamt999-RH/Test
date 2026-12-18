package com.TransferFund;


import org.testng.annotations.Test;

import com.ParabankgenericUtility.BaseClass;

public class TransferFundTest extends BaseClass{
	
	@Test
	public void Transfer() throws Throwable {
		wbu.NavigateToApplication(driver, url);
		  HP.getRegisterTab().click();
		  
		  
		  String US  =EU.getDataFromExcel("Bank", 5, 1);  
		  HP.getUsertab().sendKeys(US);
		  
		  String PS  =EU.getDataFromExcel("Bank", 5, 2);  
		  HP.getPasswodTab().sendKeys(PS);
		  
		  HP.getLoginButton().click();
		  
		  AP.getTransferTab().click();
		  Thread.sleep(2000);
		  
		  TFP.getAmountTab().sendKeys("100");
		  TFP.getTranTab().click();
	}

}
