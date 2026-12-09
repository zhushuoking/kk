package io;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/*提升拷贝的读取速度*/
public class test07_read_buffer {
    public static void main(String[] args) throws IOException {
        /*
        * public int read(byte[] buffer) 从输入流中读取一定数量的字节，并将其存储在缓冲区数组中
        * */
        FileInputStream fis = new FileInputStream("a.txt");
        byte[] buffer = new byte[2];
        int len = fis.read(buffer);
        System.out.println(len);
        String str = new String(buffer,0,len);//0开始，len结束,这里添加len参数是防止读取到垃圾数据
        System.out.print(str);
    }

}
