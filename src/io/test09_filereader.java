package io;

import java.io.FileReader;
import java.io.IOException;

/*默认使用utf-8编码解码
*
* 字符流
* */
public class test09_filereader {
    public static void main(String[] args) throws IOException {
        FileReader fr = null;
        fr = new FileReader("a.txt");
        int ch = fr.read();
        while((ch = fr.read()) != -1){
            System.out.print((char)ch);
        }
        fr.close();

    }


}
