package io_practice;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/*写一个登录小案例
* 步骤：
* 将正确的用户名和密码手动的保存在本地的userinfo.txt文件中。
* 保存格式为：username=zhangsan&password=123456
* 让用户键盘录入用户名和密码
* 比较用户录入的和正确的用户名密码是否一致
* 如果一致则打印登录成功
* 如果不一致则打印登录失败*/
public class practice004_login_demo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("userinfo.txt")) ;
        String line = br.readLine(); // 读取文件内容
        br.close(); // 关闭流
        String[] split = line.split("&");
        String[] username = split[0].split("=");
        String[] password = split[1].split("=");
        String user = username[1];
        String pwd = password[1];

        //创建输入流对象
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("请输入用户名");
            String inuse = sc.nextLine();
            System.out.println("请输入密码");
            String inpwd = sc.nextLine();

            //比较是否正确
            if (inuse.equals(user) && inpwd.equals(pwd)) {
                System.out.println("登录成功");
                break;
            } else {
                System.out.println("登录失败");
                continue;
            }
        }
    }

}
