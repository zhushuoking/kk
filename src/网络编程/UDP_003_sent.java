package 网络编程;
/*组播发送端*/
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.nio.charset.StandardCharsets;

public class UDP_003_sent {
    public static void main(String[] args) throws IOException {
        //创建MulticastSocket对象（快递公司对象）为组播对象
        MulticastSocket socket = new MulticastSocket();

        String message = "hello world";//要发送的数据
        byte[] data = message.getBytes(StandardCharsets.UTF_8);//将数据转换为字节数组
        int port = 8888;//组播端口

        //组播地址
        InetAddress address = InetAddress.getByName("224.0.0.255");

        //创建DataGramPacket对象（数据包对象）
        DatagramPacket dp = new DatagramPacket(data, data.length, address, port);

        socket.send(dp);//发送数据

        socket.close();//释放资源

    }



}
