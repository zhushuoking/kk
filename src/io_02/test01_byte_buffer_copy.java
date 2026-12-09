package io_02;

import java.io.*;

/*字节缓冲流拷贝文件*/
public class test01_byte_buffer_copy {
    public static void main(String[] args) throws IOException {
        /*利用字节缓冲流去拷贝文件
        * 字节缓存流的构造方法:
        *public BufferedInputStream(InputStream is)
        *
        * 字节缓冲输出流的构造方法:
        *public BufferedOutputStream(OutputStream os)
        * */
        //创建字节缓冲输入流
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("a.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("copy.txt"));

        //读写数据
        int n;
        while((n =bis.read())!=-1){
            bos.write(n);
        }

        //关闭数据流
        bos.close();
        bis.close();


    }
}
