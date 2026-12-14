package 网络编程;

import java.io.IOException;
import java.net.*;
/*UDP发送数据*/
/*udp协议通信*/
public class UDP_001 {
    public static void main(String[] args) throws IOException {
        //发送数据


        //1，创建DatagramSocket对象(快递公司)
        DatagramSocket ds = new DatagramSocket();

        //2，打包数据
        String str = "hello world";
        byte[] bytes = str.getBytes();
        int length = bytes.length;//数据长度
        InetAddress address = InetAddress.getByName("127.0.0.1");//目标地址
        int port = 8888;//目标端口

        DatagramPacket dp = new DatagramPacket(bytes, length, address, port);

        //发送数据
        ds.send(dp);

        //释放资源
        ds.close();

    }

}
