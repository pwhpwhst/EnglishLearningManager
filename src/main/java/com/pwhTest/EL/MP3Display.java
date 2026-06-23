package com.pwhTest.EL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

import com.pwhTest.EL.service.impl.MixGenerator;
import com.pwhTest.EL.service.impl.PhraseGenerator;
import com.pwhTest.EL.service.impl.WordGenerator;

public class MP3Display {

	//Setting for computer
//	public static final String PROJECT_PATH="F:\\useful\\workspace\\MP3Display\\";
//	public static final String CONFIG_PATH1=PROJECT_PATH+"MP3Config.json";
//	public static final String CONFIG_PATH2=PROJECT_PATH+"MP3Config.json";
//	public static final String PROJECT_WORDAUDIOSTOCK_PATH="F:\\useful\\workspace\\MP3Display\\bgm\\";



	//Setting for mobile
	public static final String PROJECT_PATH="F:\\useful\\workspace\\MP3Display\\";
	public static final String CONFIG_PATH1=PROJECT_PATH+"MP3Config.json";
	public static final String CONFIG_PATH2="file:///storage/emulated/0/Android/media/pwh/MP3Config.json";
	public static final String PROJECT_WORDAUDIOSTOCK_PATH="file:///storage/emulated/0/Android/media/pwh/MP3Display/";

//	ftp://pwhpwhst@192.168.1.254:2121/Android/media/pwh/

	public static void main(String args[]){

		String configFile1=CONFIG_PATH1;
		String configFile2=CONFIG_PATH2;
    	String outputFile=PROJECT_PATH+"MP3Display.html";
    	String templateFile=PROJECT_PATH+"MP3DisplayTemplate.html";

		JSONObject resultJson=new JSONObject();
		getNewWordsJson(resultJson);


		MixGenerator mixGenerator=new MixGenerator();
		
		mixGenerator.genFile(resultJson.toString(), configFile1,configFile2,templateFile, outputFile);
		System.out.println("done");
	}

	public static void getNewWordsJson(JSONObject resultJson) {
		String key="ed6";
		String title="ed6";
    	String textBaseFilePath=PROJECT_PATH+"\\musicList";
    	String env="Android";
    	String audioPath=PROJECT_WORDAUDIOSTOCK_PATH;
    	
    	
    	Map<String,String> districtMap=new HashMap<String,String>();
    	
    	districtMap.put("L1", "D1");
    	districtMap.put("L2", "D2");
    	districtMap.put("L3", "D3");
    	
    	String[] files=new String[] {
    			"L1.csv",
    			"L2.csv",
    			"L3.csv"};

    	Map<String,Object> input=new HashMap<String,Object>();
    	input.put("textBaseFilePath", textBaseFilePath);
    	input.put("audioPath", audioPath);
    	input.put("env", env);
    	input.put("districtMap", districtMap);
    	input.put("files", Arrays.asList(files));
    	
    	
    	WordGenerator wordGenerator=new WordGenerator();
    	JSONObject json=wordGenerator.getReplaceMentJson(input);
    	json.put("type", "W");
    	json.put("title", title);
    	json.put("priority", "900");
    	resultJson.put(key, json);
	}


	
	
	
}
