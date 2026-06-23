package com.pwhTest.EL.service.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;

import com.pwhTest.EL.service.IWordStock;



public class PhraseGenerator implements IWordStock{
	
	
	
	public JSONObject getReplaceMentJson(Map<String,Object> input) {
		
		String textBaseFilePath=(String)input.get("textBaseFilePath");
		String audioPath=(String)input.get("audioPath");
		
		Map<String,String> districtMap=(Map<String,String>)input.get("districtMap");
		List<String> files=(List<String>)input.get("files");

			JSONObject config=new JSONObject();
	    	JSONObject wordOpts=new JSONObject();

	    	for(String e:files) {
	    		String lessonFilePath=textBaseFilePath+"\\"+e;
	    		JSONArray ja=new JSONArray();
	    		if(!Files.exists(Paths.get(lessonFilePath))) {
	    			continue;
	    		}
	    		
	        	try(FileInputStream fis=new FileInputStream(lessonFilePath);
	        			Workbook workbook=new XSSFWorkbook(fis)){
	        		Sheet sheet = workbook.getSheetAt(0);
	        		int rowId=0;
	        		for(Row row:sheet) {
	        			if(rowId==0) {
	        				rowId++;
	        				continue;
	        			}
	        			String enStr=row.getCell(0).getStringCellValue();
	        			String chStr=row.getCell(1).getStringCellValue();
	        			String audio=row.getCell(2).getStringCellValue();
	        			JSONObject jo=new JSONObject();
	        			jo.put("en", enStr);
	        			jo.put("ch", chStr);
	        			jo.put("audio", audio);
	        			ja.put(jo);
	            		rowId++;
	        		}
	        	} catch (IOException e1) {
	    			// TODO Auto-generated catch block
	    			e1.printStackTrace();
	    		}
	        	wordOpts.put(e.split("\\.")[0].replaceAll("D\\d+_", ""), ja);
	    	}
	    	
			config.put("context", wordOpts);
			config.put("audioPath", audioPath);
			
			return config;
	}

	@Override
	public void genFile(String replaceMent, String configFile1,String configFile2, String templateFile, String outputFile) {
	     try (BufferedReader reader = new BufferedReader(new FileReader(templateFile));
			BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
		    String line;
		    while ((line = reader.readLine()) != null) {
		    	if(line.contains("CONFIG_REPLACEMENT")) {
		    		line=line.replace("CONFIG_REPLACEMENT", replaceMent);
		    	}
		    	
		        writer.write(line);
		        writer.newLine(); 
		    }
		} catch (IOException e) {
		    e.printStackTrace();
		}
	}
	
	@Override
	public String getReplaceMentStr(Map<String, Object> input) {
		return getReplaceMentJson(input).toString();
	}
}
