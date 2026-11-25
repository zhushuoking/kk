package io;

import java.io.FileWriter;
import java.io.IOException;

/*字符流写文件*/
public class test10_filewriter {
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("b.txt");//和字节流一样，会覆盖文件内容
        fw.write("hello world");//以字符形式写入文件
        fw.write(21456);//根据字符集编号进行编码,把编码之后的字符写入文件默认utf-8
        char [] ch = {'朱','硕','牛','逼'};//字符数组
        fw.write(ch,0,3);//写入字符数组
        fw.close();
    }
}
