package com.pwhTest.EL.service.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import org.json.JSONObject;

import com.pwhTest.EL.service.IWordStock;

public class MixGenerator implements IWordStock{
	


	@Override
	public String getReplaceMentStr(Map<String, Object> input) {
	
		return null;
	}

	public void genFile(String replaceMent, String configFile1,String configFile2, String templateFile, String outputFile) {
	  try (BufferedReader reader = new BufferedReader(new FileReader(templateFile));
//		BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) 
			  BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), "UTF-8")))
	  {
		String line;
		while ((line = reader.readLine()) != null) {
			if(line.contains("CONFIG_PATH")) {
				line=line.replace("CONFIG_PATH", configFile2);
			}
		    writer.write(line);
		    writer.newLine(); 
		    writer.flush();
		}
	  }catch(IOException e){
		  e.printStackTrace();
	  }
	  
	  
	  
	  
	  try {
		  BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(configFile1), "UTF-8"));
//		BufferedWriter writer = new BufferedWriter(new FileWriter(configFile1)) ;

		writer.write("global_config="+replaceMent);
		writer.flush();
	  } catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  }
	  
	}

	@Override
	public JSONObject getReplaceMentJson(Map<String, Object> input) {
		// TODO Auto-generated method stub
		return null;
	}
}