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
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import org.json.JSONObject;

import com.pwhTest.EL.service.impl.WordGenerator;


public class NewWords{
public static void main(String args[]){

    	String textBaseFilePath=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning";
    	String env="Android";
    	String outputFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\newWords.html";
    	String templateFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\A6-templae.html";
    	String audioPath=AssembleTrain.PROJECT_WORDAUDIOSTOCK_PATH;
    	
    	
    	Map<String,String> districtMap=new HashMap<String,String>();
    	
    	districtMap.put("20221227", "D1");
    	districtMap.put("20221228", "D1");
    	districtMap.put("20221229", "D1");
    	districtMap.put("20221230", "D1");
    	districtMap.put("20221231", "D1");
    	districtMap.put("20230101", "D1");
    	districtMap.put("20230102", "D1");
    	districtMap.put("20230103", "D1");
    	districtMap.put("20230104", "D1");
    	districtMap.put("20230105", "D1");
    	districtMap.put("20230106", "D1");

    	districtMap.put("20230109", "D2");
    	districtMap.put("20230110", "D2");
    	districtMap.put("20230112", "D2");
    	districtMap.put("20230113", "D2");
    	districtMap.put("20230114", "D2");
    	districtMap.put("20230115", "D2");
    	districtMap.put("20230122", "D2");
    	districtMap.put("20230123", "D2");

    	districtMap.put("20230206", "D3");
    	districtMap.put("20230207", "D3");
    	districtMap.put("20230208", "D3");
    	districtMap.put("20230209", "D3");
    	districtMap.put("20230212", "D3");
    	districtMap.put("20230213", "D3");
    	districtMap.put("20230214", "D3");
    	districtMap.put("20230217", "D3");
    	districtMap.put("20230311", "D3");
    	districtMap.put("20230312", "D3");

    	districtMap.put("20241004", "D4");
    	districtMap.put("20241005", "D4");
    	districtMap.put("20241006", "D4");
    	districtMap.put("20241007", "D4");
    	districtMap.put("20241012", "D4");
    	districtMap.put("20241013", "D4");

    	districtMap.put("20241017", "D5");
    	districtMap.put("20241018", "D5");
    	districtMap.put("20241019", "D5");
    	districtMap.put("20241020", "D5");
    	districtMap.put("20241024", "D5");
    	districtMap.put("20241025", "D5");
    	districtMap.put("20241027", "D5");
    	districtMap.put("20241028", "D5");
    	districtMap.put("20241029", "D5");
    	districtMap.put("20241030", "D5");

    	districtMap.put("20241119", "D6");
    	districtMap.put("20241123", "D6");
    	districtMap.put("20241124", "D6");
    	districtMap.put("20241125", "D6");
    	districtMap.put("20241215", "D6");
    	districtMap.put("20241216", "D6");
    	districtMap.put("20241228", "D6");
    	districtMap.put("20241231", "D6");
    	districtMap.put("20250101", "D6");
    	
    	
    	String[] files=new String[] {
    			"20221227.csv",
    			"20221228.csv",
    			"20221229.csv",
    			"20221230.csv",
    			"20221231.csv",
    			"20230101.csv",
    			"20230102.csv",
    			"20230103.csv",
    			"20230104.csv",
    			"20230105.csv",
    			"20230106.csv",
    			"20230109.csv",
    			"20230110.csv",
    			"20230112.csv",
    			"20230113.csv",
    			"20230114.csv",
    			"20230115.csv",
    			"20230122.csv",
    			"20230123.csv",
    			"20230206.csv",
    			"20230207.csv",
    			"20230208.csv",
    			"20230209.csv",
    			"20230212.csv",
    			"20230213.csv",
    			"20230214.csv",
    			"20230217.csv",
    			"20230311.csv",
    			"20230312.csv",
    			"20241004.csv",
    			"20241005.csv",
    			"20241006.csv",
    			"20241007.csv",
    			"20241012.csv",
    			"20241013.csv",
    			"20241017.csv",
    			"20241018.csv",
    			"20241019.csv",
    			"20241020.csv",
    			"20241024.csv",
    			"20241025.csv",
    			"20241027.csv",
    			"20241028.csv",
    			"20241029.csv",
    			"20241030.csv",
    			"20241119.csv",
    			"20241123.csv",
    			"20241124.csv",
    			"20241125.csv",
    			"20241215.csv",
    			"20241216.csv",
    			"20241228.csv",
    			"20241231.csv",
    			"20250101.csv"};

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