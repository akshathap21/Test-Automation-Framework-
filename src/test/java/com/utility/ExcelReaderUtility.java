package com.utility;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.reporters.jq.Main;

import com.ui.pojo.User;




public class ExcelReaderUtility {
	
	public static Iterator<User> readExcelFile(String fileName) throws InvalidFormatException, IOException {
	File file = new File(System.getProperty("user.dir")+"//testData//"+ fileName);
	
	XSSFWorkbook xssworkbook = new XSSFWorkbook(file);
	XSSFSheet xsssheet = xssworkbook.getSheet("LoginTestData");
	Iterator<Row> rowIterator = xsssheet.iterator();
	rowIterator.next();//skipping the header row in the sheet
	List<User> userList = new ArrayList<User>();
	while(rowIterator.hasNext()) {
//		System.out.println(rowIterator.next().getCell(0));
		Row row = rowIterator.next();
		Cell emailAddress = row.getCell(0);
		Cell password = row.getCell(1);
		System.out.println(rowIterator.next().getCell(0));
		User user = new User(emailAddress.toString(), password.toString());
		userList.add(user);
		xssworkbook.close();
		
	}
	return userList.iterator();
	
	}
			
}
