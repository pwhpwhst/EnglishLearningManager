package com.pwhTest.EL;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import org.json.JSONObject;

public class WordRevision {

	public static void main(String[] args) {
		
//		printNewWordD1UnfamiliarWords();
		//		printNewWordD2UnfamiliarWords();
				printNewWordD3UnfamiliarWords();
	}
	
	
	public static void printNewWordD1UnfamiliarWords() {
		Map<String,Object> input=new HashMap<String,Object>();
		
		String inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20221227.csv";
		Integer[] indexs=new Integer[] {
				8,14,19,22,31,54,97,100,109,110,117,135,136,148,164,179,216,222,228,231,233,237,243,245,251,252,254,257,259,264,269
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20221228.csv";
		indexs=new Integer[] {
				12,16,20,21,40,48,52,55,58,66,70,83,86,91,99,116,121,124,130,131,146,148,161,165,179,180
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20221229.csv";
		indexs=new Integer[] {
				21,33,34,35,36,38,42,47,48,60,64,69,80,88,93,96,111
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20221230.csv";
		indexs=new Integer[] {
				7,8,12,18,20,26,62,67,69,71,72,74,76,82,91,92
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);

		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20221231.csv";
		indexs=new Integer[] {
				2,6,28,35,42,43,46,49,55,59,62,81,93,99,105,117,141,159,163,164
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);

		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230102.csv";
		indexs=new Integer[] {
				7,8,52,60,62,64,85
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);

		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230103.csv";
		indexs=new Integer[] {
				2,6,22,23,46,51,59,60,67,75,78,79,81
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230104.csv";
		indexs=new Integer[] {
				2,4,5,7,10,11,12,42
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230105.csv";
		indexs=new Integer[] {
				7,9
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230106.csv";
		indexs=new Integer[] {
				1
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
	}
	
	
	public static void printUnfamiliarWords(Map<String,Object> input) {
		String inputFile=(String)input.get("inputFile");
		Integer[] indexs=(Integer[] )input.get("indexs");
		
		
		Set<Integer> indexSet=new HashSet<Integer>();
		for(Integer e:indexs) {
			indexSet.add(e);
		}
		
		
	    	int index=0;
	        try {
	            Scanner scanner = new Scanner(new File(inputFile));
	 
	            while (scanner.hasNextLine()) {
	                String line = scanner.nextLine();
	                String[] values = line.split(",");
	                JSONObject subJo=new JSONObject();
	                if(indexSet.contains(index)) {
	                	System.out.println(values[0]);
	                }
	                
	                index++;
	            }
	 
	            scanner.close();
	        } catch (FileNotFoundException e1) {
	            e1.printStackTrace();
	        }
	}
	
	
	
	public static void printNewWordD2UnfamiliarWords() {
		Map<String,Object> input=new HashMap<String,Object>();
		
		String inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230109.csv";
		Integer[] indexs=new Integer[] {
				10,13,17,21,22,30,35,38,43,67,70
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230110.csv";
		indexs=new Integer[] {
				6,1,12,18,23,37
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);

		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230112.csv";
		indexs=new Integer[] {
				10,14,15,17,18,24,28,33,42,43
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230113.csv";
		indexs=new Integer[] {
				1,3,10,11,17,25,32,39,49,52,53
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230114.csv";
		indexs=new Integer[] {
				3,6,9,15,19
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
			
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230115.csv";
		indexs=new Integer[] {
				2,5,12,13,15,20,24,27,32,79,87,93,99,100,102,113,125,128,139,140,147,156,164
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230122.csv";
		indexs=new Integer[] {
				4,5,9,10,18,23,35,41,47,49
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230123.csv";
		indexs=new Integer[] {
				7,10,19
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
	}
	
	public static void printNewWordD3UnfamiliarWords() {
		Map<String,Object> input=new HashMap<String,Object>();
		
		String inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230206.csv";
		Integer[] indexs=new Integer[] {
				3,4
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230207.csv";
		indexs=new Integer[] {
				3,7,15,22
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);

		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230208.csv";
		indexs=new Integer[] {
				8,13,17,21,22,23,24,29,34,38,43,47,48,50,58,62,67,72,80,82,87,91,99,100,105
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230209.csv";
		indexs=new Integer[] {
				5,11,13,15,22
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230212.csv";
		indexs=new Integer[] {
				4,6,7,10,12,17,30,32
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
			
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230213.csv";
		indexs=new Integer[] {
				9,10,13
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230214.csv";
		indexs=new Integer[] {
				17,19
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230217.csv";
		indexs=new Integer[] {
				8,10,17,19,20,21,27,28,33,39,40,42
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);

		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230311.csv";
		indexs=new Integer[] {
				2,4,7,11,16,17,23,25,33,36,43,48,56,59,62,64
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);

		
		
		inputFile=AssembleTrain.PROJECT_PATH+"\\wordsOfLearning\\20230312.csv";
		indexs=new Integer[] {
				17,18,1926,31,34,35,37,38,40,42,50,55,58,66,71,73
		};
		
//		System.out.println(inputFile.split("\\\\")[inputFile.split("\\\\").length-1]);
		input.put("inputFile", inputFile);
		input.put("indexs", indexs);
		printUnfamiliarWords(input);
		
		
	}
	
}
