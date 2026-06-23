package com.pwhTest.EL.service.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import org.json.JSONArray;
import org.json.JSONObject;

import com.pwhTest.EL.service.IWordStock;

public class WordGenerator implements IWordStock{
	

	
	@Override
	public JSONObject getReplaceMentJson(Map<String, Object> input) {
	
		String textBaseFilePath=(String)input.get("textBaseFilePath");
		Map<String,String> districtMap=(Map<String,String>)input.get("districtMap");
		List<String> files=(List<String>)input.get("files");
		String audioPath=(String)input.get("audioPath");

		
		
		JSONObject config=new JSONObject();
		JSONObject wordOpts=new JSONObject();
	
		for(String e:files) {
			if(e.endsWith(".csv")) {
				System.out.println("processing "+e);
				String filePath = textBaseFilePath+"\\"+e;
				JSONArray ja=new JSONArray();
		    	int index=0;
		        try {
		            Scanner scanner = new Scanner(new File(filePath),"UTF-8");
		 
		            while (scanner.hasNextLine()) {
		                String line = scanner.nextLine();
		                String[] values = line.split(",");
		                JSONObject subJo=new JSONObject();
	                	if(index==0) {
	                		
	                	}else {

	                		if(values.length>=2) {
		                		JSONObject jo=new JSONObject();
		                		jo.put("en", values[0].replaceAll("\"", ""));
		                		jo.put("ch", values[2].replaceAll("\"", ""));
		                		ja.put(jo);
	                		}
	                	}
		                index++;
		            }
		 
		            scanner.close();
		        } catch (FileNotFoundException e1) {
		            e1.printStackTrace();
		        }
		        
		        
		        
		        String dateOpt=e.replaceAll(".xlsx", "").replaceAll(".csv", "").replaceAll("D\\d+_", "");
		        String district=districtMap.get(dateOpt);
		        if(wordOpts.opt(district)==null) {
		        	wordOpts.put(district, new JSONObject());
		        }
		        
		        wordOpts.getJSONObject(district).put(dateOpt, ja);
		        
			}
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
	  }catch(IOException e){
		  e.printStackTrace();
	  }
	}

	@Override
	public String getReplaceMentStr(Map<String, Object> input) {
		return getReplaceMentJson(input).toString();
	}
}