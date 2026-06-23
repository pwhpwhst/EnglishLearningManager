package com.pwhTest.EL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

import com.pwhTest.EL.service.impl.MixGenerator;
import com.pwhTest.EL.service.impl.PhraseGenerator;
import com.pwhTest.EL.service.impl.WordGenerator;

public class AssembleTrain2 {

	//Setting for computer
//	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
//	public static final String CONFIG_PATH1=PROJECT_PATH+"wifi版\\config.json";
//	public static final String CONFIG_PATH2=PROJECT_PATH+"wifi版\\config.json";
//	public static final String PROJECT_WORDAUDIOSTOCK_PATH="F:\\useful\\workspace\\word-listening-correction\\WordAudioStock\\";
//	public static final String outputFile=PROJECT_PATH+"wifi版\\AssembleTrain.html";
//	public static final String templateFile=PROJECT_PATH+"wifi版\\A10-template.html";
//	
//	public static final String key="xslj";
//	public static final String title="新四六级";
//	public static final String textBaseFilePath=PROJECT_PATH+"\\wordsOfLearning";
//	public static final String env="Android";
//	public static final String audioPath=PROJECT_WORDAUDIOSTOCK_PATH;

	public static  String PROJECT_PATH="";
	public static  String CONFIG_PATH1="";
	public static  String CONFIG_PATH2="";
	public static  String PROJECT_WORDAUDIOSTOCK_PATH="";
	public static  String outputFile="";
	public static  String templateFile="";
	
	public static  String key="";
	public static  String title="";
	public static  String textBaseFilePath="";
	public static  String env="";
	public static  String audioPath="";
	
//	static {
//		PROJECT_PATH=PropertyUtil.getProperty("PROJECT_PATH");
//		CONFIG_PATH1=PropertyUtil.getProperty("CONFIG_PATH1");
//		CONFIG_PATH2=PropertyUtil.getProperty("CONFIG_PATH2");
//		PROJECT_WORDAUDIOSTOCK_PATH=PropertyUtil.getProperty("PROJECT_WORDAUDIOSTOCK_PATH");
//		outputFile=PropertyUtil.getProperty("outputFile");
//		templateFile=PropertyUtil.getProperty("templateFile");
//		
//		key=PropertyUtil.getProperty("key");
//		title=PropertyUtil.getProperty("title");
//		textBaseFilePath=PropertyUtil.getProperty("textBaseFilePath");
//		env=PropertyUtil.getProperty("env");
//		audioPath=PropertyUtil.getProperty("audioPath");
//	}
	

	//Setting for mobile
//	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
//	public static final String CONFIG_PATH1=PROJECT_PATH+"wifi版\\config.json";
//	public static final String CONFIG_PATH2="file:///storage/emulated/0/Android/media/pwh/config.json";
//	public static final String PROJECT_WORDAUDIOSTOCK_PATH="file:///storage/emulated/0/Android/media/pwh/words/";

//	ftp://pwhpwhst@192.168.1.254:2121/Android/media/pwh/

	public static void main(String args[]){
		
		PropertyUtil.loadProps(args[0]);
//		PropertyUtil.loadProps("F:\\useful\\workspace\\word-listening-correction\\EnglishLearningManager\\src\\main\\java\\app.properties");
//		PropertyUtil.loadProps("C:\\Users\\Administrator\\Desktop\\wordsOfLearning\\app.properties");
		
		PROJECT_PATH=PropertyUtil.getProperty("PROJECT_PATH");
		CONFIG_PATH1=PropertyUtil.getProperty("CONFIG_PATH1");
		CONFIG_PATH2=PropertyUtil.getProperty("CONFIG_PATH2");
		PROJECT_WORDAUDIOSTOCK_PATH=PropertyUtil.getProperty("PROJECT_WORDAUDIOSTOCK_PATH");
		outputFile=PropertyUtil.getProperty("outputFile");
		templateFile=PropertyUtil.getProperty("templateFile");
		
		key=PropertyUtil.getProperty("key");
		title=PropertyUtil.getProperty("title");
		textBaseFilePath=PropertyUtil.getProperty("textBaseFilePath");
		env=PropertyUtil.getProperty("env");
		audioPath=PROJECT_WORDAUDIOSTOCK_PATH;
		
		
		String configFile1=CONFIG_PATH1;
		String configFile2=CONFIG_PATH2;

		
		JSONObject resultJson=new JSONObject();
		getNewWordsJson(resultJson);
		MixGenerator mixGenerator=new MixGenerator();
		
		mixGenerator.genFile(resultJson.toString(), configFile1,configFile2,templateFile, outputFile);
		System.out.println("done");
	}

	public static void getNewWordsJson(JSONObject resultJson) {

    	
    	
    	Map<String,String> districtMap=new HashMap<String,String>();
    	
    	
    	String D1=PropertyUtil.getProperty("D1");
    	if(D1!=null) {
    		String[] dates=D1.split(",");
    		for(String d:dates) {
    			districtMap.put(d, "D1");
    		}
    	}
    	
    	String D2=PropertyUtil.getProperty("D2");
    	if(D2!=null) {
    		String[] dates=D2.split(",");
    		for(String d:dates) {
    			districtMap.put(d, "D2");
    		}
    	}
    	
    	String D3=PropertyUtil.getProperty("D3");
    	if(D3!=null) {
    		String[] dates=D3.split(",");
    		for(String d:dates) {
    			districtMap.put(d, "D3");
    		}
    	}
    	
    	String D4=PropertyUtil.getProperty("D4");
    	if(D4!=null) {
    		String[] dates=D4.split(",");
    		for(String d:dates) {
    			districtMap.put(d, "D4");
    		}
    	}
    	
    	String D5=PropertyUtil.getProperty("D5");
    	if(D5!=null) {
    		String[] dates=D5.split(",");
    		for(String d:dates) {
    			districtMap.put(d, "D5");
    		}
    	}
    	
    	String D6=PropertyUtil.getProperty("D6");
    	if(D6!=null) {
    		String[] dates=D6.split(",");
    		for(String d:dates) {
    			districtMap.put(d, "D6");
    		}
    	}
    	
    	String[] files=new String[] {};
    	String filestr=PropertyUtil.getProperty("files");
    	if(filestr!=null) {
    		files=filestr.split(",");
    	}
    	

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
