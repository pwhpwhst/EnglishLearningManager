package com.pwhTest.EL.service;

import java.util.Map;

import org.json.JSONObject;

public interface IWordStock {
	public String getReplaceMentStr(Map<String,Object> input);
	public JSONObject getReplaceMentJson(Map<String,Object> input);
	public void genFile(String replaceMent, String configFile1,String configFile2,String tempFile,String destFile);
}
