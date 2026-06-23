package com.pwhTest.Leetcode;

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
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class LEET_Code_Train {


	static class Entity{
		int id;
		String title;
		String level;
		String status;
		String lock;
		
		Entity(int id,String title,String level,String status,String lock){
			this.id=id;
			this.title=title;
			this.level=level;
			this.status=status;
			this.lock=lock;
		}
	}
	
		public static void pickUpIssues_2() throws IOException {
		       String filePath = "C:\\Users\\Administrator\\Desktop\\面试刷题\\leetcode归总.xlsx";
		        Workbook workbook = new XSSFWorkbook(filePath);
		        Sheet sheet = workbook.getSheetAt(2); 
		        

		        List<Entity> list=new ArrayList<Entity>();
		   
		   int easy=0;
		   int middle=0;
		   int hard=0;
		   int easy_done=0;
		   int middle_done=0;
		   int hard_done=0;
		   int rowId=0;
		   for (Row row : sheet) {
			   if(rowId==0) {
				   rowId++;
				   continue;
			   }else {
				   int index=(int)row.getCell(1).getNumericCellValue();
				   list.add(new Entity(index,row.getCell(1).getStringCellValue(),row.getCell(2).getStringCellValue(),row.getCell(4).getStringCellValue(),""));
				   
				   if(row.getCell(2).getStringCellValue().equals("简单")) {
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   easy_done++;
					   }
					   easy++;
				   }else if(row.getCell(2).getStringCellValue().equals("中等")){
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   middle_done++;
					   }
					   middle++;
				   }else if(row.getCell(2).getStringCellValue().equals("困难")){
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   hard_done++;
					   }
					   hard++;
				   }
				   rowId++;
			   }
	        }
		   
		   System.out.println("简单："+easy_done+"/"+easy);
		   System.out.println("中等："+middle_done+"/"+middle);
		   System.out.println("困难："+hard_done+"/"+hard);
		   
	       Set<Integer> numbers = new HashSet<>();
	        Random random = new Random();
	        
	        while (numbers.size() < 3) {
	            int number = random.nextInt(list.size()); // 生成0到100的随机数
	            if(list.get(number).level.equals("中等") &&list.get(number).status.equals("pending")) {
	            	numbers.add(number);
	            }
	        }
		   
	        for(Integer n:numbers) {
	        	System.out.println(list.get(n).title);
	        }
		}
		
		
		public static void makePlan() throws IOException {
		       String filePath = "C:\\Users\\Administrator\\Desktop\\面试刷题\\leetcode归总.xlsx";
		       int planEasyNum=100;
		       int planMiddleNum=100;
		       int planHardNum=100;
		       String outputPath = "C:\\Users\\Administrator\\Desktop\\a2.csv";
		       
		        Workbook workbook = new XSSFWorkbook(filePath);
		        Sheet sheet = workbook.getSheetAt(5); 
		        

		        List<Entity> list=new ArrayList<Entity>();
		   
		   int easy=0;
		   int middle=0;
		   int hard=0;
		   int easy_done=0;
		   int middle_done=0;
		   int hard_done=0;
		   int rowId=0;
		   for (Row row : sheet) {
			   if(rowId==0) {
				   rowId++;
				   continue;
			   }else {
				   int index=(int)row.getCell(0).getNumericCellValue();
				   String lock="";
				   if(row.getCell(3)!=null) {
					   lock=row.getCell(3).getStringCellValue();
				   }
				   list.add(new Entity(index,row.getCell(1).getStringCellValue(),row.getCell(2).getStringCellValue(),row.getCell(4).getStringCellValue(),lock));
				   
				   if(row.getCell(2).getStringCellValue().equals("简单")) {
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   easy_done++;
					   }
					   easy++;
				   }else if(row.getCell(2).getStringCellValue().equals("中等")){
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   middle_done++;
					   }
					   middle++;
				   }else if(row.getCell(2).getStringCellValue().equals("困难")){
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   hard_done++;
					   }
					   hard++;
				   }
				   rowId++;
			   }
	        }
		   
		   System.out.println("简单："+easy_done+"/"+easy);
		   System.out.println("中等："+middle_done+"/"+middle);
		   System.out.println("困难："+hard_done+"/"+hard);
		   
	       Set<Integer> numbers = new HashSet<>();
	        Random random = new Random();
	        
	        while (numbers.size() < planEasyNum) {
	            int number = random.nextInt(list.size()); // 生成0到100的随机数
	            if(list.get(number).level.equals("简单") &&list.get(number).status.equals("pending")&&list.get(number).lock.equals("")) {
	            	numbers.add(number);
	            }
	        }
	        while (numbers.size() < planEasyNum+planHardNum) {
	            int number = random.nextInt(list.size()); // 生成0到100的随机数
	            if(list.get(number).level.equals("中等") &&list.get(number).status.equals("pending")&&list.get(number).lock.equals("")) {
	            	numbers.add(number);
	            }
	        }
		   
	        List<Entity> resultList=new ArrayList<Entity>();
	        for(Integer n:numbers) {
	        	resultList.add(list.get(n));
	        }
	        Collections.shuffle(resultList);
	        
	        

		      FileWriter writer = new FileWriter(outputPath);
		      List<String> list2=new ArrayList<String>();
		      list2.add("编号");
		      list2.add("title");
		      list2.add("等级");
		      list2.add("注意点");
		      list2.add("完成情况");
		      list2.add("分类");
		      list2.add("小分类");
		      list2.add("能一次通过");
		      writeLine(writer, list2);

			  for(int i1=0;i1<resultList.size();i1++) {
			  	
				  list2=new ArrayList<String>();
				  list2.add(String.valueOf(resultList.get(i1).id));
				  list2.add(resultList.get(i1).title);
				  list2.add(resultList.get(i1).level);
				  list2.add("");
				  list2.add(resultList.get(i1).status);
				  list2.add("");
				  list2.add("");
				  list2.add("");
				  writeLine(writer, list2);
			      
			      
			  }
			  writer.close();
			  System.out.println(outputPath+" 文件写入成功！");
	        
		}
		
		
		
		public static void showCompleteStatus() throws IOException {
		       String filePath = "C:\\Users\\Administrator\\Desktop\\面试刷题\\leetcode归总.xlsx";
		        Workbook workbook = new XSSFWorkbook(filePath);
		        Sheet sheet = workbook.getSheetAt(5); 
		        

		   
		   int easy=0;
		   int middle=0;
		   int hard=0;
		   int easy_done=0;
		   int middle_done=0;
		   int hard_done=0;
		   int rowId=0;
		   for (Row row : sheet) {
			   if(rowId==0) {
				   rowId++;
				   continue;
			   }else {
				   
				   if(row.getCell(2).getStringCellValue().equals("简单")) {
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   easy_done++;
					   }
					   easy++;
				   }else if(row.getCell(2).getStringCellValue().equals("中等")){
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   middle_done++;
					   }
					   middle++;
				   }else if(row.getCell(2).getStringCellValue().equals("困难")){
					   if(row.getCell(4).getStringCellValue().equals("done")||row.getCell(4).getStringCellValue().equals("understanding")) {
						   hard_done++;
					   }
					   hard++;
				   }
				   rowId++;
			   }
	        }
		   
		   System.out.println("简单："+easy_done+"/"+easy);
		   System.out.println("中等："+middle_done+"/"+middle);
		   System.out.println("困难："+hard_done+"/"+hard);
		}
	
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
		
		
		
		public static void main(String[] args) throws IOException {
//			pickUpIssues(); 
//			updateIssueStatus();
//			showCompleteStatus();
			makePlan();
		}
		
	
		
}
