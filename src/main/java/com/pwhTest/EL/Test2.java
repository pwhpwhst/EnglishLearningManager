package com.pwhTest.EL;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;



public class Test2 {

	

	
	public static void main(String[] args) throws IOException {
	       String filePath = "C:\\Users\\Administrator\\Desktop\\面试刷题\\leetcode归总.xlsx";
	       
	       String[] ids=new String[] {
	    		   "143",
	    		   "234",
	    		   "457",
	    		   "287",
	    		   "100",
	    		   "222",
	    		   "101",
	    		   "226",
	    		   "377",
	    		   "563",
	    		   "617",
	    		   "508",
	    		   "572",
	    		   "543",
	    		   "654",
	    		   "687",
	    		   "87",
	    		   "102",
	    		   "429",
	    		   "690",
	    		   "559",
	    		   "662",
	    		   "671",
	    		   "513",
	    		   "515",
	    		   "637",
	    		   "103",
	    		   "107",
	    		   "257",
	    		   "623",
	    		   "653",
	    		   "104",
	    		   "111",
	    		   "112",
	    		   "113",
	    		   "129"
	       };
	       
	        Workbook workbook = new XSSFWorkbook(filePath);
	        Sheet sheet = workbook.getSheetAt(3); 
	        Map<String,String> map=new HashMap<String,String>();
	        Map<String,String> map2=new HashMap<String,String>();
	        int rowId=0;
		   for (Row row : sheet) {
			   if(rowId==0) {
				   rowId++;
				   continue;
			   }else {
				   
				   String str=row.getCell(0).getStringCellValue();
				   String str2=row.getCell(1).getStringCellValue();
				   String index=str.split("\\.")[0];
//				   System.out.println(str);
				   map.put(index, str);
				   map2.put(index, str2);
				   rowId++;
			   }
	        }
		   
		   for(String e:ids) {
			   System.out.println(map2.get(e));
		   }
		   
			   
			   
	}
			
}
		
	
		


	
		
		
		
		
		
		
		
		
		
		

