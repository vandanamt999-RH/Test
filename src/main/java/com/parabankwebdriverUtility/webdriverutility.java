package com.parabankwebdriverUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webdriverutility {
	
	
	
	 public void maximizeWindow(WebDriver driver) {
	        driver.manage().window().maximize();
	    }
	 
	 public void NavigateToApplication(WebDriver driver,String URL) {
			driver.get(URL);
		}

	 
	 public void waitForElement(WebDriver driver, WebElement element) {
	        WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(element));
	    }
	        
	 
	 public void handleDropdown(WebElement element, String text)
	 {
	     Select s = new Select(element);
	     s.selectByVisibleText(text);
	 }

}
