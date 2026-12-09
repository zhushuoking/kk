package io_02;


import java.io.*;

/*实现一个程序运行次数的小程序,要求如下:
* 1,当程序运行超过3次给出提示:本软件只能免费使用3次,欢迎注册会员后继续使用
* 2,程序运行演示如下:
*   第一次运行控制台输出:欢迎使用本软件,第1次免费
*   第二次运行控制台输出:欢迎使用本软件,第2次免费
*   第三次运行控制台输出:欢迎使用本软件,第3次免费
*   第四次运行控制台输出:本软件只能免费使用3次,欢迎注册会员后继续使用
* */
public class practice02_run_count {
    static void main(String[] args) throws IOException {
        //1,把次数文件读取到内存中
        int count;
        BufferedReader br = new BufferedReader(new FileReader("count.txt"));
        String line = br.readLine();
        br.close();//io流随用随创建,不用随时关闭
        count = Integer.parseInt(line);
        count = count + 1;


        //2,判断次数是否超过3次
        if(count>3){
            System.out.println("本软件只能免费使用3次,欢迎注册会员后继续使用");
        }else{
            System.out.println("欢迎使用本软件,"+count+"次免费");
        }
        BufferedWriter bw = new BufferedWriter(new FileWriter("count.txt"));
        bw.write(count+"");
        bw.close();




    }
}
