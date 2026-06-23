package com.pwhTest.EL;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class IELTETextHandle {
	public static void main(String[] args) {
		
		
		String srcfolder=AssembleTrain.PROJECT_PATH+"\\IELTS_TESTS\\text";
		String targetfolder=AssembleTrain.PROJECT_PATH+"\\IELTS_TESTS\\upload";
		
		String[] params=new String[] {
				"T1,雅思真题20201119",
				"T5,雅思真题20201123",
				"T9,雅思真题20201125",
				"T13,雅思真题20201127",
				"T17,雅思真题December_Exam"
		};
		
		
		for(String e:params) {
			String srcFile=srcfolder+"\\"+e.split(",")[0]+".txt";
			String destFile=targetfolder+"\\"+e.split(",")[1]+".txt";
	       try (BufferedReader reader = new BufferedReader(new FileReader(srcFile));
	          BufferedWriter writer = new BufferedWriter(new FileWriter(destFile))) {
	
	         String line;
	         int index=1;
	         while ((line = reader.readLine()) != null) {
	             writer.write("#"+index+" "+line);
	             writer.newLine(); // 添加新行，以便在目标文件中保持原文件的格式
	             index++;
	         }
	     } catch (IOException e1) {
	         e1.printStackTrace();
	     }			
		}
		
		
		System.out.println("done");
		


		
		
	}
}
