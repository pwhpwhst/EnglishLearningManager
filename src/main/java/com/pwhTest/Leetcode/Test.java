package com.pwhTest.Leetcode;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;

import com.pwhTest.Leetcode.LEET_Code_Train.Entity;

public class Test {
	public static void main(String[] args) throws IOException {
		
	       String filePath = "C:\\Users\\Administrator\\Desktop\\面试刷题\\leetcode归总.xlsx";
	        Workbook workbook = new XSSFWorkbook(filePath);
	        Sheet sheet = workbook.getSheetAt(5); 
       
	        int rowId=0;
	        Map<Integer,String> mapT=new HashMap<Integer,String>();
			   for (Row row : sheet) {
				   if(rowId==0) {
					   rowId++;
					   continue;
				   }else {
					   
					   String level=row.getCell(2).getStringCellValue();
					   int titleId=(int)row.getCell(0).getNumericCellValue();
					   mapT.put(titleId, level);

					   rowId++;
				   }
		        }
		
			   sheet = workbook.getSheetAt(7); 
			   rowId=0;
		
			   for (Row row : sheet) {
				   if(rowId==0) {
					   rowId++;
					   continue;
				   }else {
					   
					   String source=row.getCell(0).getStringCellValue();
					   int titleId=(int)row.getCell(1).getNumericCellValue();
					   if("常规".equals(source)) {
						   System.out.println(mapT.get(titleId));
					   }else {
						   System.out.println("unknown");
					   }

					   rowId++;
				   }
		        }

	}
	
//	public static void main(String[] args) throws IOException {
//		updateIssueStatus();
//	}
	

	
	
	public static void updateIssueStatus() throws IOException {
	    String filePath = "C:\\Users\\Administrator\\Desktop\\面试刷题\\leetcode归总.xlsx";
	    String outputPath = "C:\\Users\\Administrator\\Desktop\\a2.csv";
	    Workbook workbook = new XSSFWorkbook(filePath);
	    Sheet sheet = workbook.getSheetAt(2); 
	    
	    int rowId=0;
	    Map<Integer,String> map1=new HashMap<Integer,String>();
	    for (Row row : sheet) {
			   if(rowId==0) {
				   rowId++;
				   continue;
			   }else {
				   int index=(int)row.getCell(0).getNumericCellValue();
				   String status=row.getCell(4).getStringCellValue();
				   map1.put(index, status);
				   rowId++;
			   }
	    }
	    
	    sheet = workbook.getSheetAt(5);
	    rowId=0;
	    List<Map<String,String>> list=new ArrayList<Map<String,String>>();
	    for (Row row : sheet) {
			   if(rowId==0) {
				   rowId++;
				   continue;
			   }else {
				   int index=(int)row.getCell(0).getNumericCellValue();
				   String title=row.getCell(1).getStringCellValue();
				   String level=row.getCell(2).getStringCellValue();
				   String lock="";
				   if(row.getCell(3)!=null) {
					   lock=row.getCell(3).getStringCellValue();
				   }
				   String status="pending";
				   if(map1.get(index)!=null) {
					   status=map1.get(index);
				   }
				   Map<String,String> map=new HashMap<String,String>();
				   map.put("index", String.valueOf(index));
				   map.put("title", title);
				   map.put("level", level);
				   map.put("lock", lock);
				   map.put("status", status);
				   list.add(map);

				   rowId++;
			   }
	    }
	    
      FileWriter writer = new FileWriter(outputPath);
      List<String> list2=new ArrayList<String>();
      list2.add("编号");
      list2.add("title");
      list2.add("等级");
      list2.add("Lock");
      list2.add("完成情况");
      writeLine(writer, list2);

	  for(int i1=0;i1<list.size();i1++) {
	  	
		  list2=new ArrayList<String>();
		  list2.add(list.get(i1).get("index"));
		  list2.add(list.get(i1).get("title"));
		  list2.add(list.get(i1).get("level"));
		  list2.add(list.get(i1).get("lock"));
		  list2.add(list.get(i1).get("status"));
		  writeLine(writer, list2);
	      
	      
	  }
	  writer.close();
	  System.out.println(outputPath+" 文件写入成功！");
	}
	
	
    private static void writeLine(FileWriter writer, List<String> values) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            sb.append("\"").append(values.get(i)).append("\"");
            if (i != values.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("\n");
        writer.append(sb.toString());
    }
}
