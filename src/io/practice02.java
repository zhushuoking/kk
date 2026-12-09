package io;

import java.io.*;

/*文件的解密和加密*/
public class practice02_encrypt_decrypt {
    static void main(String[] args) throws IOException {
        //^ :异或符号  1^1=0  1^0=1  0^0=0
        //如果符号的两边为数字，转换为二进制进行异或运算
        //100^10=110,110^10=100还原了,因此可以进行文件的加密和解密

        //加密文件,1,创建对象关联原始文件
        File file = new File("C:\\Users\\48639\\Desktop\\截屏文件\\屏幕截图 2026-11-25 143635.png");
        FileInputStream fis = new FileInputStream("encrypted.png");
        FileOutputStream fos = new FileOutputStream(file);
        int b;
        while((b=fis.read())!=-1){
            fos.write(b^1);
        }
        fos.close();
        fis.close();
        /*假如想解码或者加密只需要吧文件路径改一下就可以了*/

    }
}
