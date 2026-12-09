package io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class test05_read_loop {
    public static void main(String[] args) throws IOException {
        /*
        字节输入流循环读取
        */

        //创建对象
        FileInputStream fis = new FileInputStream("a.txt");

        //循环读取
        int b;
        while ((b = fis.read()) != -1) {
            System.out.print((char) b);
        }
        fis.close(); // 释放资源


    }
}
