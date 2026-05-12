package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import com.contants.Env;

public abstract class PropertiesUtil {
// this class is created to read the files in the config folder
	public static String readProperty(Env env , String constantName) {
		
		File propFile = new File(System.getProperty("user.dir")+ "\\config\\"+env+".properties");
		FileReader fileReader = null;
		Properties properties = null;
		try {
			fileReader = new FileReader(propFile);
		
		 properties = new Properties();
		
			properties.load(fileReader);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return  properties.getProperty(constantName);
	}

}
