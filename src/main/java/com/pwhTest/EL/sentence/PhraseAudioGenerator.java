package com.pwhTest.EL.sentence;

import com.alibaba.fastjson.JSON;
import okhttp3.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Base64;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;

public class PhraseAudioGenerator {

//	应用管理界面
//	https://console.volcengine.com/speech/service/8?AppID=4538301119
	
    public static final String HOST = "openspeech.bytedance.com";
    public static final String API_URL = "https://" + HOST + "/api/v1/tts";
    public static final String ACCESS_TOKEN = "euAaInx85bHtr98rX1tyKInVEsA1ZOrh";
    
    public static final String appid = "4538301119";
    public static final String cluster = "volcano_tts";

    public static void main(String[] args) throws IOException {
//    	String content="Save my live";
//    	genAudio(content,MD5Util.md5(content)+".mp3");
    	
    	String textFolder="F:\\useful\\workspace\\word-listening-correction\\Daily_IELTS\\text";

//    	refreshXlsxFile( textFolder);
    	createAudio(textFolder);
    }
    
    public static void createAudio(String textFolder) throws EncryptedDocumentException, IOException {
        File folder = new File(textFolder+"\\audio");
        folder.mkdir();  
        
    	folder = new File(textFolder);
    	String[] fileList=folder.list();
    	
    	for(String file:fileList) {
    		
    		if(file.endsWith(".xlsx")) {
    			
    	        Workbook inputWorkbook = WorkbookFactory.create(new File(textFolder+"\\"+file));
    	        Sheet inputSheet = inputWorkbook.getSheetAt(0);
    	        int index=0;
    	        for (Row row : inputSheet) {
    	        	if(index==0) {
    	        		index++;
    	        		continue;
    	        	}else {
    	        		System.out.println("Handling "+file+","+index);
    	        		String content=row.getCell(0).getStringCellValue();
    	        		String outputFile=textFolder+"\\audio\\"+MD5Util.md5(content)+".mp3";
    	        		genAudio(content,outputFile);
    	        		index++;
    	        	}

    	        }
    	        
    		}
    	}
    }
    
    public static void refreshXlsxFile(String textFolder) throws EncryptedDocumentException, IOException {
        File folder = new File(textFolder+"\\new");
        folder.mkdir();  
        
    	folder = new File(textFolder);
    	String[] fileList=folder.list();
    	for(String file:fileList) {
//    		System.out.println(file);
    		
    		if(file.endsWith(".xlsx")) {
    			
    	        // 创建一个新的Excel工作簿（Workbook）
    	        Workbook workbook = new XSSFWorkbook();
    	        // 创建一个工作表（Sheet）
    	        Sheet sheet = workbook.createSheet(file.split("\\.")[0].split("_")[1]);


    	        // 创建行（Row）和单元格（Cell），并写入数据
    	        Row row2 = sheet.createRow(0); // 创建第一行
    	        Cell cell2 = row2.createCell(0); 
    	        cell2.setCellValue("en"); 
    	        cell2 = row2.createCell(1); 
    	        cell2.setCellValue("ch"); 
    	        cell2 = row2.createCell(2); 
    	        cell2.setCellValue("audio"); 

    	        Workbook inputWorkbook = WorkbookFactory.create(new File(textFolder+"\\"+file));
    	        Sheet inputSheet = inputWorkbook.getSheetAt(0);
    	        int index=0;
    	        for (Row row : inputSheet) {
    	        	if(index==0) {
    	        		index++;
    	        		continue;
    	        	}else {
    	        		row2 = sheet.createRow(index++);
    	        		cell2 = row2.createCell(0);
    	        		cell2.setCellValue(row.getCell(0).getStringCellValue());
    	        		cell2 = row2.createCell(1); 
    	        		cell2.setCellValue(row.getCell(1).getStringCellValue());
    	        		cell2 = row2.createCell(2); 
    	        		cell2.setCellValue(MD5Util.md5(row.getCell(0).getStringCellValue()));
    	        	}

    	        }
    	        
    	        
    	        // 写入到文件系统
    	        try (FileOutputStream outputStream = new FileOutputStream(textFolder+"\\new\\"+file)) {
    	            workbook.write(outputStream);
    	            workbook.close(); // 关闭工作簿以释放资源
    	        } catch (IOException e) {
    	            e.printStackTrace();
    	        }
    			
    		}
    	}
    }
    
    public static void genAudio(String text,String filePath) throws IOException {
	      TtsRequest ttsRequest = new TtsRequest(text);
	      ttsRequest.getApp().setAppid(appid);
	      ttsRequest.getApp().setToken(ACCESS_TOKEN);
	      ttsRequest.getApp().setCluster(cluster);
	
	      String audioBase64=post(API_URL, JSON.toJSONString(ttsRequest));
	      
	      // 1.Base64解码成二进制字节数组
	      byte[] audioBytes = Base64.getDecoder().decode(audioBase64);
	
	      // 2.字节数组写入mp3文件
	      try (FileOutputStream fos = new FileOutputStream(filePath)) {
	          fos.write(audioBytes);
	      }
	      System.out.println("音频文件生成成功");
    }

    public static String post(String url, String json) throws IOException {
        OkHttpClient client = new OkHttpClient();
        RequestBody body = RequestBody.create(json, MediaType.get("application/json; charset=utf-8"));
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .header("Authorization", "Bearer; " + ACCESS_TOKEN)
                .build();
        try (Response response = client.newCall(request).execute()) {
        	JSONObject jo=new JSONObject(response.body().string());
        	return jo.getString("data");
        }
    }

}
