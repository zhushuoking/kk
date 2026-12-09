package io_practice;

import cn.hutool.core.util.ReUtil;
import cn.hutool.http.HttpUtil;

import java.util.ArrayList;
import java.util.List;

/*使用hutool包快速进行网站的爬取*/
public class practice002_crawl_hutool {
    static void main(String[] args) {

        //定义网址
        String strNet = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";//百家姓
        String strNet2 = "http://www.haoming8.cn/baobao/10881.html";
        String strNet3 = "http://www.haoming8.cn/baobao/7641.html";

        //爬取网站数据
        String fstr = HttpUtil.get(strNet);
        String boy = HttpUtil.get(strNet2);
        String girl = HttpUtil.get(strNet3);


        //利用正则表达式进行获取数据
        List<String> stringsTemp = ReUtil.findAll("([\\u4e00-\\u9fa5]{4})(，|。)", fstr, 1);
        ArrayList<String> strings = new ArrayList<>();
        for (String string : stringsTemp) {

            for (int i = 0; i < string.length(); i++) {
                String ch = String.valueOf(string.charAt(i));//charAt()返回的是char类型，需要转换为String
                strings.add(ch);
            }
        }


    }
}
