package com.ParabankFileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesFile {
	
	 public String readDataFromPropertyFile(String key) throws Exception {

	        FileInputStream fis = new FileInputStream(
	            "C:\\Users\\USER\\ParaBannk-workplace\\ParabankAutomation\\src\\main\\resources\\config.properties");

	        Properties prop = new Properties();
	        prop.load(fis);

	        String value = prop.getProperty(key);

	        fis.close();

	        return value;
	    }
	 

}
