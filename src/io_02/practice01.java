package io_02;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

import java.util.Comparator;

/*把洛神赋的乱序给排序为正确的段落*/
public class practice01_sort_luoshenfu {
    static void main(String[] args) throws IOException {
        //读取数据
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\48639\\Desktop\\洛神赋.txt"));
        String line;//readLine()可以读取一整行
        ArrayList<String> list = new ArrayList<>();
        while((line = br.readLine()) != null){
            //System.out.println(line);
            list.add(line);//把读到的数据存放到容器中
        }
        //排序
        Collections.sort(list,new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int i1 = Integer.parseInt(o1.split("\\.")[0]);
                int i2 = Integer.parseInt(o2.split("\\.")[0]);
                return i1-i2;
            }
        });
        BufferedWriter bw = new BufferedWriter(new FileWriter("洛神赋排序.txt"));
        for (String s : list) {
            bw.write(s);
            bw.newLine();
        }

        br.close();
        bw.close();

    }
}
