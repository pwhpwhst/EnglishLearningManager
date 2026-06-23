package com.pwhTest.EL.sentence;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

import com.pwhTest.EL.service.impl.MixGenerator;
import com.pwhTest.EL.service.impl.PhraseGenerator;
import com.pwhTest.EL.service.impl.SentenceGenerator;
import com.pwhTest.EL.service.impl.WordGenerator;

public class AssembleTrain3 {

	//Setting for computer
//	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
//	public static final String CONFIG_PATH1=PROJECT_PATH+"IELTS2\\config.json";
//	public static final String CONFIG_PATH2=PROJECT_PATH+"IELTS2\\config.json";



	//Setting for mobile
	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
	public static final String CONFIG_PATH1=PROJECT_PATH+"IELTS2\\sentenceConfig.json";
	public static final String CONFIG_PATH2="file:///storage/emulated/0/Android/media/pwh/sentenceConfig.json";


//	ftp://pwhpwhst@192.168.1.254:2121/Android/media/pwh/

	public static void main(String args[]){

		String configFile1=CONFIG_PATH1;
		String configFile2=CONFIG_PATH2;
    	String outputFile=PROJECT_PATH+"IELTS2\\SentenceAudioTrain.html";
    	String templateFile=PROJECT_PATH+"IELTS2\\A0-template.html";
		
		JSONObject resultJson=new JSONObject();
		getNewWordsJson(resultJson);


		MixGenerator mixGenerator=new MixGenerator();
		
		mixGenerator.genFile(resultJson.toString(), configFile1,configFile2,templateFile, outputFile);
		System.out.println("done");
	}

	public static void getNewWordsJson(JSONObject resultJson) {
		String key="ys20260315";
		String title="雅思20260315";
    	String textBaseFilePath=PROJECT_PATH+"\\sentenceOfLearning";
    	String env="Android";
    	
    	
    	Map<String,String> districtMap=new HashMap<String,String>();
    	
    	districtMap.put("20221227", "D1");
    	districtMap.put("20221228", "D1");

    	districtMap.put("20230109", "D2");
    	districtMap.put("20230110", "D2");

    	
    	
    	String[] files=new String[] {
    			"20221227.csv",
    			"20221228.csv",
    			"20230109.csv",
    			"20230110.csv"
    			};

    	Map<String,Object> input=new HashMap<String,Object>();
    	input.put("textBaseFilePath", textBaseFilePath);
    	input.put("env", env);
    	input.put("districtMap", districtMap);
    	input.put("files", Arrays.asList(files));
    	
    	
    	SentenceGenerator wordGenerator=new SentenceGenerator();
    	JSONObject json=wordGenerator.getReplaceMentJson(input);
    	json.put("title", title);
    	json.put("priority", "900");
    	resultJson.put(key, json);
	}

	
	
	
	
}
