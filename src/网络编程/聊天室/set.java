package 网络编程.聊天室;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Scanner;

import java.net.DatagramPacket;

/*发送端*/
public class set {
    static void main(String[] args) throws IOException {
      //1创建DatagramSocket对象
        DatagramSocket socket = new DatagramSocket();

        while(true){



                System.out.println("请输入要发送的数据：");
                Scanner sc = new Scanner(System.in);//用来接收数据
                String str = sc.nextLine();



                byte[] data = str.getBytes();//将字符串转换为字节数组
                int length = data.length;
                int port =8888;//设置发送端口
                InetAddress address = InetAddress.getByName("localhost");//设置发送地址

                //打包数据
                DatagramPacket packet = new DatagramPacket(data,length,address,port);//创建数据包
                socket.send(packet);//发送数据包
            if(str.equals("exit")){

                break;
            }



        }
        socket.close();//释放资源


    }

}
