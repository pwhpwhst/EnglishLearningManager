package com.pwhTest.EL;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;

public class PhraseRevision {

	public static void main(String[] args) {
		String inputFile=AssembleTrain.PROJECT_PATH+"\\WL\\chapter11S\\text\\L5.xlsx";
		Integer[] indexs=new Integer[] {
				6,7,12,20,24,32,37,40,41,53,60,61,65,69,71,72,73,76,80,87,114,120,126,129
		};

		Set<Integer> indexSet=new HashSet<Integer>();
		for(Integer e:indexs) {
			indexSet.add(e);
		}
		
		
//	    	int index=0;
//	        try {
//	            Scanner scanner = new Scanner(new File(inputFile));
//	 
//	            while (scanner.hasNextLine()) {
//	                String line = scanner.nextLine();
//	                String[] values = line.split(",");
//	                JSONObject subJo=new JSONObject();
//	                if(indexSet.contains(index)) {
//	                	System.out.println(values[0]);
//	                }
//	                
//	                index++;
//	            }
//	 
//	            scanner.close();
//	        } catch (FileNotFoundException e1) {
//	            e1.printStackTrace();
//	        }
		
    	try(FileInputStream fis=new FileInputStream(inputFile);
    			Workbook workbook=new XSSFWorkbook(fis)){
    		
    		Sheet sheet = workbook.getSheetAt(0);
    		int rowId=0;
    		for(Row row:sheet) {
    			if(rowId==0) {
    				rowId++;
    				continue;
    			}
    			
	            if(indexSet.contains(rowId)) {
	    			String enStr=row.getCell(0).getStringCellValue();
	    			System.out.println(enStr);
	            }
    			

    			
        		rowId++;
    		}
    		
    	} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		
		
		
	}
	
}
