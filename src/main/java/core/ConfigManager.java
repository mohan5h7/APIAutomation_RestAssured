package core;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
	
	
	//THis doesn't allows object creation
	private ConfigManager() 
	{
		
	}
	
	//It Handles Key values Pairs stored in .properties file.
	private static Properties configProperties = new Properties();

	//Load environment required properties file
	public static void loadConfig(String env) 
	{
		try 
		
		{
			
	        
			String filePath = "src/test/resources/Config/" + env.toLowerCase() + ".properties";
			FileInputStream fis = new FileInputStream(filePath);
			configProperties.load(fis);
		}
		catch(IOException e) {
			throw new RuntimeException("Failed to load properties for environment: " + env,e);
			
		}
		
	}
	
	//Get String Property Value
	public static String getProperty(String key) 
	{
		return configProperties.getProperty(key);
		
	}
	
	//Get Int Property Value
	public static int getIntProperty(String key) {
	    return Integer.parseInt(configProperties.getProperty(key));
	}

	
	
    
    
    
}
