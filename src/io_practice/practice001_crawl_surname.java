package io_practice;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*爬取百家姓制作假数据*/
public class practice001_crawl_surname {
    static void main(String[] args) throws IOException {
        //定义变量来表示网址
        String strNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";//百家姓
        String strNet2 = "http://www.haoming8.cn/baobao/10881.html";
        String strNet3 = "http://www.haoming8.cn/baobao/7641.html";


        String str = webCraw(strNet);

        ArrayList<String> list = getData(str,"[\\u4e00-\\u9fa5]{4}(，|。)",1);
        System.out.println(list);

    }
    private static ArrayList<String> getData(String strNet, String regex, int k) throws MalformedURLException {
        ArrayList<String> list = new ArrayList<>();//创建集合用来保存数据
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(strNet);
        while (matcher.find()) {
           String group = matcher.group();
           System.out.println(group);
        }
        return list;


    }
    public static String webCraw(String strNet) throws IOException {
        StringBuilder sb = new StringBuilder();
        URL url = new URL(strNet);//创建一个URl对象
        URLConnection conn = url.openConnection();//链接这个网址
        InputStreamReader isr = new InputStreamReader(conn.getInputStream());//创建一个输入流来读取网址内容,把字节流变成字符流
        int ch;
        while ((ch = isr.read()) != -1) {
            sb.append((char) ch);

        }
        isr.close();
        return sb.toString();



    }
}
