package io;
import java.io.*;

/*字节流:可以读写所有类型的数据
*
* 字符流:.....
* */
public class practice_copydir {
    /*需求: 拷贝一个文件夹,考虑子文件夹*/
    static void main(String[] args) throws IOException {


        //1.创建对象表示数据源
        File src = new File("D:\\java_code\\a2_test_data");

        //2.创建对象表示数据目的地
        File dest = new File("D:\\java_code\\test_data_copy");

        //3.调用方法开始拷贝
        copyDir(src, dest);
    }

    //作用拷贝文件夹,参数1:数据源,参数2:数据目的地
    private static void copyDir(File src, File dest) throws IOException {
        //递归
        //1,进入数据源
        dest.mkdirs();
        File[] files = src.listFiles();

        //2,遍历数组
        for (File file : files) {

            if(file.isFile()){
                //如果是文件,拷贝
                FileInputStream fis = new FileInputStream(file);//创建输入流对象
                FileOutputStream fos = new FileOutputStream(new File(dest, file.getName()));//创建输出流对象，表示数据目的地
                byte[] b = new byte[1024];
                int len;
                while((len = fis.read(b))!=-1){
                    fos.write(b, 0, len);
                }
                fos.close();
                fis.close();

            }
            else {
                //如果不是文件,递归
                copyDir(file, new File(dest, file.getName()));
            }


        }
        //3,判断文件拷贝
        //4,判断文件夹递归

    }
}
