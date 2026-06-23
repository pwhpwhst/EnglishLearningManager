package com.pwhTest.EL.sentence;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;

import com.pwhTest.EL.service.impl.MixGenerator;
import com.pwhTest.EL.service.impl.PhraseGenerator;
import com.pwhTest.EL.service.impl.SentenceGenerator;
import com.pwhTest.EL.service.impl.WordGenerator;

public class AssembleTrain4 {

	//Setting for computer
	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
	public static final String CONFIG_PATH1=PROJECT_PATH+"BEC\\sentenceConfig.json";
	public static final String CONFIG_PATH2=PROJECT_PATH+"BEC\\sentenceConfig.json";



	//Setting for mobile
//	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
//	public static final String CONFIG_PATH1=PROJECT_PATH+"IELTS2\\sentenceConfig.json";
//	public static final String CONFIG_PATH2="file:///storage/emulated/0/Android/media/pwh/sentenceConfig.json";


//	ftp://pwhpwhst@192.168.1.254:2121/Android/media/pwh/

	public static void main(String args[]){

		String configFile1=CONFIG_PATH1;
		String configFile2=CONFIG_PATH2;
    	String outputFile=PROJECT_PATH+"BEC\\SentenceAudioTrain.html";
    	String templateFile=PROJECT_PATH+"BEC\\A0-template.html";
		
		JSONObject resultJson=new JSONObject();
		getNewWordsJson(resultJson);


		MixGenerator mixGenerator=new MixGenerator();
		
		mixGenerator.genFile(resultJson.toString(), configFile1,configFile2,templateFile, outputFile);
		System.out.println("done");
	}

	public static void getNewWordsJson(JSONObject resultJson) {
		String textBaseFilePath="F:\\useful\\workspace\\word-listening-correction\\sentenceOfLearning2";
    	File directory = new File(textBaseFilePath);
    	String[] files = directory.list();
    	List<String> fileList=new ArrayList<String>();
    	for(String f:files) {
    		if(f.endsWith(".xlsx")) {
    			JSONObject json=new JSONObject();
    	    	json.put("title", f.split("\\.")[0]);
    	    	json.put("priority", 0);
    	    	
    	    	String lessonFilePath=textBaseFilePath+"\\"+f;
    	    	JSONArray ja=new JSONArray();
	        	try(FileInputStream fis=new FileInputStream(lessonFilePath);
	        		Workbook workbook=new XSSFWorkbook(fis)){
	        		Sheet sheet = workbook.getSheetAt(0);
	        		for(Row row:sheet) {
	        			String enStr=row.getCell(0).getStringCellValue();
	        			ja.put(enStr);
	        		}
	        	} catch (IOException e1) {
	    			// TODO Auto-generated catch block
	    			e1.printStackTrace();
	    		}
	        	json.put("sentenceList", ja);
	        	resultJson.put(f.split("\\.")[0], json);
    		}
    	}
	}

	
	
	
	
}
