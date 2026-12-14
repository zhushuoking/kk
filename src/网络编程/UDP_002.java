package 网络编程;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.DatagramPacket;
/*UDP接收数据*/
public class UDP_002 {
    static void main(String[] args) throws IOException {
        //1，创建DatagramSocket对象
        DatagramSocket ds = new DatagramSocket(8888);

        //2,接收数据包
        byte[] bytes = new byte[1024];
        DatagramPacket dp = new DatagramPacket(bytes, bytes.length);

        //该方法会阻塞，直到收到数据包，要不然一直停在这个地方
        ds.receive(dp);

        //3,解析数据包
        byte[] data = dp.getData();
        int length = dp.getLength();
        int port = dp.getPort();
        InetAddress address = dp.getAddress();

        System.out.println("收到数据："+ new String(data, 0, length));
        System.out.println("该数据是从"+address+"的"+port+"端口发送来的");

        ds.close(); //释放资源

    }
}
