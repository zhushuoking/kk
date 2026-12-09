package io_zip;
import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/*解压*/
public class test01_unzip {
    public static void main(String[] args) throws IOException {
        File src = new File("D:\\java_code\\a2_test_data.zip");//源文件
        File dest = new File("data_unzip");//目标文件
        unzip(src, dest);

    }

    public static void unzip(File src, File dest) throws IOException {

        ZipInputStream zis = new ZipInputStream(new FileInputStream(src));
        ZipEntry entry ;
        while ((entry = zis.getNextEntry()) != null) {
            if(entry.isDirectory()){
                //如果是文件夹
                File dir = new File(dest, entry.getName());
                dir.mkdirs();
            }
            else{
                //如果是文件
                int b ;
                FileOutputStream fos = new FileOutputStream(new File(dest, entry.getName()));
                while((b = zis.read()) != -1){
                    fos.write(b);
                }
                fos.close();
                zis.closeEntry();


            }
        }

        zis.close();

    }

}
