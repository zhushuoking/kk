package io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/*字节输入流
*
* 步骤：1.创建字节输入流对象
*
*
*      2.读数据
*       read表示读数据,且读一次指针向后移动一个字节
*
*      3.释放资源
*
*
* */
public class test04_Filein {
    public static void main(String[] args) throws IOException {
        //1.创建字节输入流对象
        FileInputStream fis = new FileInputStream("a.txt");//如果对象不存在直接报错


        //2.读数据
        int data = fis.read();//返回的int类型数据，表示读到的字节数据，如果返回-1表示读到文件末尾
        System.out.println((char)data);//强制转换为char类型


        //3.释放资源
        fis.close();

    }
}
