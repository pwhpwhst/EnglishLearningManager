package com.pwhTest.EL;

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
import java.util.Arrays;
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
import com.pwhTest.EL.service.impl.PhraseGenerator;



public class DailyIELTS{
	
	public static void main(String args[]){
		
		String textBaseFilePath=AssembleTrain.PROJECT_PATH+"\\Daily_IELTS\\text";
		String audioPath=AssembleTrain.PROJECT_DAILY_IELTS_PATH;
		String env="Android";
		String outputFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\Daily_IELTS.html";
		String templateFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\A7-template.html";
		

		Map<String,String> districtMap=new HashMap<String,String>();
		
		districtMap.put("L1", "D1");
		String[] files=new String[] {
				"L1.xlsx"
				};
		
		Map<String,Object> input=new HashMap<String,Object>();
		input.put("textBaseFilePath", textBaseFilePath);
		input.put("audioPath", audioPath);
		input.put("env", env);
		input.put("outputFile", outputFile);
		input.put("templateFile", templateFile);
		input.put("districtMap", districtMap);
		input.put("files", Arrays.asList(files));
		
	
		PhraseGenerator phraseGenerator=new PhraseGenerator();
		String jsonStr=phraseGenerator.getReplaceMentStr(input);
		phraseGenerator.genFile(jsonStr,null,null, templateFile, outputFile);
		System.out.println("done");
		
	}

}
