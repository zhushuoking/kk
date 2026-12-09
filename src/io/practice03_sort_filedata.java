package io;

import java.io.*;
import java.util.ArrayList;

//修改文件中的数据
public class practice03_sort_filedata {
    public static void main(String[] args) throws IOException {
        /*文本文件中有一下数据:
        * 2-1-9-4-7-8
        * 将文件中的数据进行排序,变成一下数据:
        * 1-2-4-7-8-9*/

        //获取数据
        FileReader fr = new FileReader("a.txt");
        StringBuilder sb = new StringBuilder();
        int len ;
        while((len = fr.read())!=-1){
            sb.append((char)len);
        }
        fr.close();
        //System.out.println(sb);

        //排序
        String str = sb.toString();
        String []arr = str.split("-");
        ArrayList<Integer> list = new ArrayList<>();
        for (String s : arr) {
            int num = Integer.parseInt(s);
            list.add(num);
        }
        list.sort(null);
        System.out.println(list);

        //写数据
        FileWriter fw = new FileWriter("a.txt");
        for (int i = 0; i < list.size(); i++) {
            if(i == list.size()-1){
                fw.write(list.get(i)+"");

            }else{
                fw.write(list.get(i)+"-");

            }

        }
        fw.close();



    }
}
