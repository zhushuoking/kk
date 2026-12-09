package io_02;
import java.io.*;


/*字符缓冲流*/
public class test02_char_buffer {
    static void main(String[] args) throws IOException {
        /*字符缓冲输入流:
        * 构造方法:
        * public BufferedReader(Reader r)
        *
        * 特有方法:
        * public String readLine() 读取一行数据
        * */

        //创建字符缓冲输入流
        BufferedReader br = new BufferedReader(new FileReader("a.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("b.txt"));
        String line;
        //readLine方法在读取的时候,一次性读一整行,遇到回车换行结束但它不会把回车换行读到内存中
        while((line = br.readLine()) != null){
            bw.write(line);
            bw.newLine();//写入回车换行
        }
        bw.close();
        br.close();
    }

}
