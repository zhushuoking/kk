package 网络编程;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

/*客户端：多次发送数据
* 服务端：接收多次数据，并打印*/
public class practice001_c {
    //客户端
    public static void main(String[] args) throws IOException {
        //1,创建Socket对象
        Socket socket = new Socket("127.0.0.1",8888);
        //2,发送数据
        OutputStream out = socket.getOutputStream();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("请输入要发送的数据：");

            String s = sc.nextLine();


            out.write(s.getBytes());
            if("exit".equals(s)){

                break;
            }

        }
        //3,关闭资源
        socket.close();


    }
}
