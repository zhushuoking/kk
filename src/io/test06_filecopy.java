package io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class test06_filecopy {
    public static void main(String[] args) throws IOException {
        /*文件拷贝到当前模块下
        *
        * */

        //创建字节输入流对象
        FileInputStream fis = new FileInputStream("D:\\test06.png");

        //创建字节输出流对象
        FileOutputStream fos = new java.io.FileOutputStream("copy.png");

        //拷贝
        int b;
        while((b = fis.read()) != -1)
            fos.write(b);

        //先开的后关，后开的先关
        fos.close();
        fis.close();
    }
}
