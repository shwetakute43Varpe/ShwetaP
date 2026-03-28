package genericUtility;

import java.io.FileInputStream;


import java.util.Properties;

public class PropertiesFileUtility {

	public String toReadDataFromPropertiesFile(String key) throws Throwable//parameterization
	{
		FileInputStream fis = new FileInputStream("./src/test/resources/CommonData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value= prop.getProperty(key);
		return value;//converting method return type, void to string
	}
}
