package io_zip;
import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/*压缩*/
public class test02_zip {
    public static void main(String[] args) throws IOException {
        File src = new File("D:\\test.txt");
        File dest = new File("D:\\");
        zip(src, dest);
    }

    public static void zip(File src, File dest) throws IOException {
        //创建压缩流关联压缩包
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(new File(dest,"test.zip")));
        //创建zipEntry对象,表示压缩包里每一个文件和文件夹
        ZipEntry entry = new ZipEntry("test.txt");
        //把zipEntry对象放入压缩流
        zos.putNextEntry(entry);
        //读取文件内容
        FileInputStream fis = new FileInputStream(src);
        int b;
        while((b = fis.read())!= -1){
            zos.write(b);
        }
        zos.close();
        fis.close();

    }
}
