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
import java.util.Map;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;

import com.pwhTest.EL.service.impl.PhraseGenerator;




public class WLWordsChapter5{

	public static void main(String args[]){
		
		String textBaseFilePath=AssembleTrain.PROJECT_PATH+"\\WL\\chapter5\\text";
		String env="Android";
		String outputFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\WL_C5.html";
		String templateFile=AssembleTrain.PROJECT_PATH+"\\wifi版\\A7-template.html";
		String audioPath=AssembleTrain.PROJECT_CHAPTER5_PATH;
		
			Map<String,String> districtMap=new HashMap<String,String>();
			
			districtMap.put("L1", "D1");
			districtMap.put("L2", "D1");
			districtMap.put("L3", "D1");
			districtMap.put("L4", "D1");
			districtMap.put("L5", "D1");
			districtMap.put("L6", "D1");
			districtMap.put("L7", "D1");
			districtMap.put("L8", "D1");

		
			
			String[] files=new String[] {
					"L1.xlsx",
					"L2.xlsx",
					"L3.xlsx",
					"L4.xlsx",
					"L5.xlsx",
					"L6.xlsx",
					"L7.xlsx",
					"L8.xlsx"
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
