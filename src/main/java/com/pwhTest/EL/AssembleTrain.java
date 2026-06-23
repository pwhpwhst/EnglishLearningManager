package com.pwhTest.EL;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;

import com.pwhTest.EL.service.impl.MixGenerator;
import com.pwhTest.EL.service.impl.PhraseGenerator;
import com.pwhTest.EL.service.impl.WordGenerator;

public class AssembleTrain {

	//Setting for computer
//	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
//	public static final String CONFIG_PATH1=PROJECT_PATH+"wifi版\\config.json";
//	public static final String CONFIG_PATH2=PROJECT_PATH+"wifi版\\config.json";
//	public static final String PROJECT_WORDAUDIOSTOCK_PATH="F:\\useful\\workspace\\word-listening-correction\\WordAudioStock\\";
//	public static final String PROJECT_CHAPTER5_PATH="F:\\useful\\workspace\\word-listening-correction\\WL\\chapter5\\audio\\";
//	public static final String PROJECT_CHAPTER11_PATH="F:\\useful\\workspace\\word-listening-correction\\WL\\chapter11S\\audio\\";
//	public static final String PROJECT_DAILY_IELTS_PATH="F:\\useful\\workspace\\word-listening-correction\\Daily_IELTS\\audio\\";
//	public static final String ARCHIVE_PATH=PROJECT_PATH+"wifi版\\config.json";

	//Setting for mobile
	public static final String PROJECT_PATH="F:\\useful\\workspace\\word-listening-correction\\";
	public static final String CONFIG_PATH1=PROJECT_PATH+"wifi版\\config.json";
	public static final String CONFIG_PATH2="file:///storage/emulated/0/Android/media/pwh/config.json";
	public static final String PROJECT_WORDAUDIOSTOCK_PATH="file:///storage/emulated/0/Andr oid/media/pwh/words/";
	public static final String PROJECT_CHAPTER5_PATH="file:///storage/emulated/0/Android/media/pwh/phrase/";
	public static final String PROJECT_CHAPTER11_PATH="file:///storage/emulated/0/Android/media/pwh/phrase/";
	public static final String PROJECT_DAILY_IELTS_PATH="file:///storage/emulated/0/Android/media/pwh/phrase/";
	public static final String ARCHIVE_PATH=PROJECT_PATH+"wifi版\\config.json";

//	ftp://pwhpwhst@192.168.1.254:2121/Android/media/pwh/
//	F:\\useful\workspace\word-listening-correction\wifi版\助记工具.xls
	
	public static void main(String args[]){

		       genApp();
//		       viewSimpleJson();
//			archiveApp();
	}
	
	
	static class  GenBean{
		boolean isWord;
    	String key;
    	String title;
    	String textBaseFilePath;
    	String env;
    	String audioPath;
    	String type;
    	String priority;
    	
    	GenBean(boolean isWord,String key,String title,String textBaseFilePath,String env,String audioPath,
    			String type,String priority){
    		this.isWord=isWord;
    		this.key=key;
    		this.title=title;
    		this.textBaseFilePath=textBaseFilePath;
    		this.env=env;
    		this.audioPath=audioPath;
    		this.type=type;
    		this.priority=priority;
    	}
    	
    }
	
	
	public static void genApp() {
		String configFile1=CONFIG_PATH1;
		String configFile2=CONFIG_PATH2;
    	String outputFile=PROJECT_PATH+"wifi版\\AssembleTrain.html";
    	String templateFile=PROJECT_PATH+"wifi版\\A10-template.html";
		
		JSONObject resultJson=new JSONObject();

		
		List<GenBean> genBeanList=new ArrayList<GenBean>();
		
		genBeanList.add(new GenBean(true,"xslj","新四六级",PROJECT_PATH+"\\wordsOfLearning","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","900"));
		genBeanList.add(new GenBean(true,"jslj","旧四六级",PROJECT_PATH+"\\otherCountryAccent\\austria\\text","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","700"));
		genBeanList.add(new GenBean(true,"wld3zhd4z","王陆第3章和第4章",PROJECT_PATH+"\\WL\\chapter3","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","600"));
		genBeanList.add(new GenBean(true,"wld11z","王陆第11章",PROJECT_PATH+"\\WL\\chapter11","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","500"));
		genBeanList.add(new GenBean(false,"wld5zdy","王陆第5章短语",PROJECT_PATH+"\\WL\\chapter5\\text","Android",PROJECT_CHAPTER5_PATH,"P","400"));
		genBeanList.add(new GenBean(false,"wld11zdy","王陆第11章短语",PROJECT_PATH+"\\WL\\chapter11S\\text","Android",PROJECT_CHAPTER11_PATH,"P","300"));
		genBeanList.add(new GenBean(false,"ystlrclx","雅思听力日常练习",PROJECT_PATH+"\\Daily_IELTS\\text","Android",PROJECT_DAILY_IELTS_PATH,"P","200"));
		genBeanList.add(new GenBean(true,"xslj+","新四六级+",PROJECT_PATH+"\\reversion\\wordsOfLearning","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","800"));


		
		genBeanList.add(new GenBean(true,"xsljzlx","新四六级总练习",PROJECT_PATH+"\\derivation\\xsljzlx\\archive","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","800"));
		genBeanList.add(new GenBean(true,"xslj20251222","新四六级20251222",PROJECT_PATH+"\\derivation\\xslj20251222\\archive","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","800"));
		genBeanList.add(new GenBean(true,"xslj20251118","新四六级20251118",PROJECT_PATH+"\\derivation\\xslj20251118\\archive","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","800"));

		
		genBeanList.add(new GenBean(true,"ewysdc","额外雅思单词",PROJECT_PATH+"\\IELES_WORD","Android",PROJECT_WORDAUDIOSTOCK_PATH,"W","800"));



		for(GenBean e:genBeanList) {
			genJson(e, resultJson);
		}
		
		
		MixGenerator mixGenerator=new MixGenerator();
		
		mixGenerator.genFile(resultJson.toString(), configFile1,configFile2,templateFile, outputFile);
		System.out.println("done");
	}
	
	
	static class ArchiveBean{
		String srcPath;
		boolean isWord;
		boolean withDistrict;
		String key;
		String archivePath;
		
		ArchiveBean(String srcPath,boolean isWord,boolean withDistrict,String key,String archivePath){
			this.srcPath=srcPath;
			this.isWord=isWord;
			this.withDistrict=withDistrict;
			this.key=key;
			this.archivePath=archivePath;
		}
	}
	
	
	public static void archiveApp() {

		
		String inputJson="C:\\Users\\Administrator\\Desktop\\config(4).json";
		
		List<ArchiveBean> archiveBeanList=new ArrayList<ArchiveBean>();
		
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"xsljzlx","F:\\useful\\workspace\\word-listening-correction\\derivation\\xsljzlx\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"xslj","F:\\useful\\workspace\\word-listening-correction\\wordsOfLearning\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"xslj+","F:\\useful\\workspace\\word-listening-correction\\reversion\\wordsOfLearning\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"wld3zhd4z","F:\\useful\\workspace\\word-listening-correction\\WL\\chapter3\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,false,true,"wld5zdy","F:\\useful\\workspace\\word-listening-correction\\WL\\chapter5\\text\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"jslj","F:\\useful\\workspace\\word-listening-correction\\otherCountryAccent\\austria\\text\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"xslj20251222","F:\\useful\\workspace\\word-listening-correction\\derivation\\xslj20251222\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"wld11z","F:\\useful\\workspace\\word-listening-correction\\WL\\chapter11\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,false,true,"ystlrclx","F:\\useful\\workspace\\word-listening-correction\\Daily_IELTS\\text\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,false,true,"wld11zdy","F:\\useful\\workspace\\word-listening-correction\\WL\\chapter11S\\text\\archive"));
		archiveBeanList.add(new ArchiveBean(inputJson,true,true,"xslj20251118","F:\\useful\\workspace\\word-listening-correction\\derivation\\xslj20251118\\archive"));
		
	
		
		for(ArchiveBean e:archiveBeanList) {
			archiveWordStock(e);
		}
		

	}
	
	
	private static void viewSimpleJson() {
		String inputJson="F:\\useful\\workspace\\word-listening-correction\\wifi版\\config.json";
		
		String str=null;
        try (BufferedReader br = new BufferedReader(new FileReader(inputJson))) {
            String line;
            while ((line = br.readLine()) != null) {
            	str=line;
                break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        str= str.substring(str.indexOf("=")+1);
        
        JSONObject jo=new JSONObject(str);
        
        
        
        for(String k1:jo.keySet()) {
        	System.out.println(k1);
        	System.out.println(jo.getJSONObject(k1).getString("title"));
            for(String k2:jo.getJSONObject(k1).getJSONObject("context").keySet()) {
            	
            	if(jo.getJSONObject(k1).getJSONObject("context").optJSONObject(k2)!=null) {
                    for(String k3:jo.getJSONObject(k1).getJSONObject("context").getJSONObject(k2).keySet()) {
                    	jo.getJSONObject(k1).getJSONObject("context").getJSONObject(k2).put(k3, new ArrayList<String>());
                    }           		
            	}else {
            		jo.getJSONObject(k1).getJSONObject("context").put(k2,  new ArrayList<String>());
            	}

            }
        	
        }
        
        System.out.println(jo.toString().replaceAll(",", ",\n"));
		
	}

	
	public static void archiveWords(String key,boolean withDistrict,String textBaseFilePath,String inputJson) {
		String str=null;
        try (BufferedReader br = new BufferedReader(new FileReader(inputJson))) {
            String line;
            while ((line = br.readLine()) != null) {
            	str=line;
                break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        str= str.substring(str.indexOf("=")+1);
        
        JSONObject jo=new JSONObject(str);
    	
    	
        for(String k1:jo.keySet()) {
        	if(k1.equals(key)) {
                for(String k2:jo.getJSONObject(k1).getJSONObject("context").keySet()) {
                	
                	if(jo.getJSONObject(k1).getJSONObject("context").optJSONObject(k2)!=null) {
                		

	                        for(String k3:jo.getJSONObject(k1).getJSONObject("context").getJSONObject(k2).keySet()) {
	                            String fileName=k3;
	                            if(withDistrict) {
	                            	fileName=k2+"_"+k3;
	                            }
	                            try {
	                                FileWriter writer = new FileWriter(textBaseFilePath+"\\"+fileName+".csv");
	                                List<String> list=new ArrayList<String>();
	                                list.add("english");
	                                list.add("property");
	                                list.add("chinese");
	                                writeLine(writer, list);	
	                                
	                                for(int i1=0;i1<jo.getJSONObject(k1).getJSONObject("context").getJSONObject(k2).getJSONArray(k3).length();i1++) {
	                                	String ch=jo.getJSONObject(k1).getJSONObject("context").getJSONObject(k2).getJSONArray(k3).getJSONObject(i1).getString("ch");
	                                	String en=jo.getJSONObject(k1).getJSONObject("context").getJSONObject(k2).getJSONArray(k3).getJSONObject(i1).getString("en");
	                                	
	                                	list.clear();
	    	                        	list.add(en);
	    	                        	list.add("");  
	    	                        	list.add(ch);
	    	                        	writeLine(writer, list);
	                                }
    	                        	writer.close();
                                    System.out.println(fileName+".csv 文件写入成功！");
	                                
	                            }catch (IOException e) {
	                                 System.out.println(fileName+".csv 文件写入失败：" + e.getMessage());
	                            }
	                        	
	                        }  
                        }
                	}

                }       		
        	}
 
	}
	
	
	public static void archivePhrase(String key,boolean withDistrict,String textBaseFilePath,String inputJson) {
		


		String str=null;
        try (BufferedReader br = new BufferedReader(new FileReader(inputJson))) {
            String line;
            while ((line = br.readLine()) != null) {
            	str=line;
                break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        str= str.substring(str.indexOf("=")+1);
        
        JSONObject jo=new JSONObject(str);
    	
    	
        for(String k1:jo.keySet()) {
        	if(k1.equals(key)) {
                for(String k2:jo.getJSONObject(k1).getJSONObject("context").keySet()) {
                	
                	if(jo.getJSONObject(k1).getJSONObject("context").optJSONArray(k2)!=null) {
                		
                		
                        Workbook workbook = new XSSFWorkbook();
                        // 创建一个工作表sheet
                        Sheet sheet = workbook.createSheet(k2);
                        
                        Row row;
                        Cell cell;
                        
                        row = sheet.createRow(0);
                        cell = row.createCell(0);
                        cell.setCellValue("en"); 
                        cell = row.createCell(1);
                        cell.setCellValue("ch"); 
                        cell = row.createCell(2);
                        cell.setCellValue("timestamp"); 
                        
                        for(int i1=0;i1<jo.getJSONObject(k1).getJSONObject("context").getJSONArray(k2).length();i1++) {
                        	
                        	String ch=jo.getJSONObject(k1).getJSONObject("context").getJSONArray(k2).getJSONObject(i1).getString("ch");
                        	String en=jo.getJSONObject(k1).getJSONObject("context").getJSONArray(k2).getJSONObject(i1).getString("en");
                        	String timestamp=jo.getJSONObject(k1).getJSONObject("context").getJSONArray(k2).getJSONObject(i1).getString("timestamp");
                        	
                        	row = sheet.createRow(i1+1);
                            cell = row.createCell(0);
                            int index=en.indexOf(" ");
                            cell.setCellValue(en.substring(index+1)); 
                            cell = row.createCell(1);
                            cell.setCellValue(ch); 
                            cell = row.createCell(2);
                            cell.setCellValue(timestamp); 
                        }

                        String fileName=k2;
                        
                        if(withDistrict) {
                        	int num=Integer.valueOf(k2.replace("L", ""));
                        	String district="";
                        	if((num%10)==0) {
                        		district="D"+(num/10);
                        	}else {
                        		district="D"+(num/10+1);
                        	}
                        	fileName=district+"_"+k2;
                        }

                        try (FileOutputStream outputStream = new FileOutputStream(textBaseFilePath+"\\"+fileName+".xlsx")) {
                            workbook.write(outputStream);
                            workbook.close(); // 关闭工作簿以释放资源
                            System.out.println(fileName+".xlsx 文件写入成功！");
                        } catch (IOException e) {
                            e.printStackTrace();
                            System.out.println(fileName+".xlsx 文件写入成功！");
                        }


                        }
                	}

                }       		
        	}
 
	}	
	
	
	public static void archiveWordStock(ArchiveBean input) {
		if(input.isWord) {
			archiveWords( input.key,input.withDistrict, input.archivePath, input.srcPath);
		}else {
			archivePhrase( input.key,input.withDistrict, input.archivePath, input.srcPath);
		}
	}
	
	


	

	
	
    private static void writeLine(FileWriter writer, List<String> values) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            sb.append("\"").append(values.get(i)).append("\"");
            if (i != values.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("\n");
        writer.append(sb.toString());
    }
	
    public static void genJson(GenBean genBean,JSONObject resultJson) {
    	System.out.println("handling "+genBean.title+", "+genBean.key);
    	if(genBean.isWord) {
    		genWordJson( genBean, resultJson);
    	}else {
    		genPhraseJson( genBean, resultJson);
    	}
    }
    
    public static void genWordJson(GenBean genBean,JSONObject resultJson) {
    	Map<String,String> districtMap=new HashMap<String,String>();
    	
    	File directory = new File(genBean.textBaseFilePath);
    	String[] files = directory.list();
    	List<String> fileList=new ArrayList<String>();
    	for(String f:files) {
    		if(f.endsWith(".csv")) {
    			districtMap.put(f.replace(".csv", "").split("_")[1], f.replace(".csv", "").split("_")[0]);
    			fileList.add(f);
    		}
    	}
    	
    	Collections.sort(fileList);
    	
    	Map<String,Object> input=new HashMap<String,Object>();
    	input.put("textBaseFilePath", genBean.textBaseFilePath);
    	input.put("audioPath", genBean.audioPath);
    	input.put("env", genBean.env);
    	input.put("districtMap", districtMap);
    	input.put("files", fileList);
    	
    	
    	WordGenerator wordGenerator=new WordGenerator();
    	JSONObject json=wordGenerator.getReplaceMentJson(input);
    	json.put("type", genBean.type);
    	json.put("title", genBean.title);
    	json.put("priority", genBean.priority);
    	resultJson.put(genBean.key, json);
    }
    
    

    public static void genPhraseJson(GenBean genBean,JSONObject resultJson) {
    	Map<String,String> districtMap=new HashMap<String,String>();
    	
    	File directory = new File(genBean.textBaseFilePath);
    	String[] files = directory.list();
    	List<String> fileList=new ArrayList<String>();
    	for(String f:files) {
    		if(f.endsWith(".xlsx")) {
    			districtMap.put(f.replace(".xlsx", "").split("_")[1], f.replace(".xlsx", "").split("_")[0]);
    			fileList.add(f);
    		}
    	}
    	
    	Collections.sort(fileList);
    	
    	Map<String,Object> input=new HashMap<String,Object>();
    	input.put("textBaseFilePath", genBean.textBaseFilePath);
    	input.put("audioPath", genBean.audioPath);
    	input.put("env", genBean.env);
    	input.put("districtMap", districtMap);
    	input.put("files", fileList);
    	
    	
		PhraseGenerator phraseGenerator=new PhraseGenerator();
		JSONObject json=phraseGenerator.getReplaceMentJson(input);
    	json.put("type", genBean.type);
    	json.put("title", genBean.title);
    	json.put("priority", genBean.priority);
    	resultJson.put(genBean.key, json);
    	
    }
	

}
