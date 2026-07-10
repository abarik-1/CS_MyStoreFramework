package com.mystore.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ReadConfig {
	Properties properties;
	
	String path = "C:\\Users\\hp\\Selenium\\JavaTraining\\MyStoreV1\\Configuration\\config.properties";
	
	public ReadConfig() {
		properties = new Properties();
		try {
			FileInputStream fis = new FileInputStream(path);
			properties.load(fis);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public String getBaseUrl() {
		String value = properties.getProperty("baseUrl");
		
		if(value!=null) 
			return value;
		else
			throw new RuntimeException("URL not specified");
	}
	
	public String getBrowser() {
	String value = properties.getProperty("browser");
		
		if(value!=null) 
			return value;
		else
			throw new RuntimeException("Browser not specified");
	}

}
