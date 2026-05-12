package com.ui.dataprovider;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.ui.pojo.TestData;
import com.ui.pojo.User;
import com.utility.CSVUtility;
import com.utility.ExcelReaderUtility;

public class LoginDataProvider {

	@DataProvider (name = "LoginDataprovider")
	public static Iterator<Object[]> loginDataProvider() throws FileNotFoundException {
		
		Gson gson = new Gson();
		File testDatafile = new File(System.getProperty("user.dir")+"\\testData\\loginData.json");
		FileReader fileReader = new FileReader(testDatafile);
		TestData data = gson.fromJson(fileReader, TestData.class);
		
		List<Object[]> dataToReturn = new ArrayList<Object[]>();
		
		for(User user:data.getData()) {
			dataToReturn.add(new Object[] {user});
		}
		return dataToReturn.iterator();
	}
	
	@DataProvider (name = "loginCSVDataProvider")
	public static Iterator<User> loginCSVDataProvider() {
		return CSVUtility.readCSVFile("loginData.csv");
		
	}
	
	@DataProvider (name = "loginExcelDataProvider")
	public static Iterator<User> loginExcelDataProvider() throws InvalidFormatException, IOException {
		return ExcelReaderUtility.readExcelFile("loginData.xlsx");
		
	}

}
