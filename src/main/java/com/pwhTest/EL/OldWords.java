package com.pwhTest.EL;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import org.json.JSONArray;
import org.json.JSONObject;

import com.pwhTest.EL.service.impl.WordGenerator;


public class OldWords{

	public static void main(String args[]){

    	String textBaseFilePath=AssembleTrain.PROJECT_PATH+"\\otherCountryAccent\\austria\\text";
    	String env="Android";
    	String outputFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\oldWords.html";
    	String templateFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\A6-templae.html";
    	String audioPath=AssembleTrain.PROJECT_WORDAUDIOSTOCK_PATH;
    	
    	Map<String,String> districtMap=new HashMap<String,String>();
    	
    	districtMap.put("L1", "D1");
    	districtMap.put("L2", "D1");
    	districtMap.put("L3", "D1");
    	districtMap.put("L4", "D1");
    	districtMap.put("L5", "D1");
    	districtMap.put("L6", "D1");
    	districtMap.put("L7", "D1");
    	districtMap.put("L8", "D1");
    	districtMap.put("L9", "D1");
    	districtMap.put("L10", "D1");
    	
    	districtMap.put("L11", "D2");
    	districtMap.put("L12", "D2");
    	districtMap.put("L13", "D2");
    	districtMap.put("L14", "D2");
    	districtMap.put("L15", "D2");
    	districtMap.put("L16", "D2");
    	districtMap.put("L17", "D2");
    	districtMap.put("L18", "D2");
    	
    	String[] files=new String[] {"L1.csv","L2.csv","L3.csv","L4.csv","L5.csv",
    			"L6.csv","L7.csv","L8.csv","L9.csv","L10.csv",
    			"L11.csv","L12.csv","L13.csv","L14.csv","L15.csv",
    			"L16.csv","L17.csv","L18.csv"};
    	
    	Map<String,Object> input=new HashMap<String,Object>();
    	input.put("textBaseFilePath", textBaseFilePath);
    	input.put("audioPath", audioPath);
    	input.put("env", env);
    	input.put("outputFile", outputFile);
    	input.put("templateFile", templateFile);
    	input.put("districtMap", districtMap);
    	input.put("files", Arrays.asList(files));
    	
    	
    	WordGenerator wordGenerator=new WordGenerator();
    	String jsonStr=wordGenerator.getReplaceMentStr(input);
    	wordGenerator.genFile(jsonStr,null,null, templateFile, outputFile);
    	System.out.println("done");
    	
	}
}