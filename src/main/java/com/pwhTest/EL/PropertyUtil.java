package com.pwhTest.EL;
import java.io.*;
import java.util.Properties;

/**
 * Desc:properties文件获取工具类
 * Created by hafiz.zhang on 2016/9/15.
 */
public class PropertyUtil {
    private static Properties props;


    synchronized static public void loadProps(String path){
        props = new Properties();
        InputStream in = null;
        try {
			//第一种，通过类加载器进行获取properties文件流
        	in =new FileInputStream(path);
//            in = PropertyUtil.class.getClassLoader().getResourceAsStream(path);
            InputStreamReader isr = new InputStreamReader(in, "UTF-8");
			//第二种，通过类进行获取properties文件流
			//in = PropertyUtil.class.getResourceAsStream("/jdbc.properties");
            props.load(isr);
        } catch (FileNotFoundException e) {
            System.out.println("properties文件未找到");
        } catch (IOException e) {
        	 System.out.println("出现IOException");
        } finally {
            try {
                if(null != in) {
                    in.close();
                }
            } catch (IOException e) {
            	 System.out.println("properties文件流关闭出现异常");
            }
        }
        System.out.println("加载properties文件内容完成...........");
        System.out.println("properties文件内容：" + props);
    }

    public static String getProperty(String key){

        return props.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {

        return props.getProperty(key, defaultValue);
    }


}