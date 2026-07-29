package com.example.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import jdk.jfr.internal.Logger;

public class ConfigReader {

	private Properties props = new Properties();

	public ConfigReader() {
		try {
			InputStream input = new FileInputStream("src/test/resources/config.properties");
			this.props.load(input);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public String getHubUrl() {
		return props.getProperty("hub_url");
	}
	
	public String getAppbUrl() {
		return props.getProperty("app_url");
	}

}
