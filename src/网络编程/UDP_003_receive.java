package 网络编程;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
public class UDP_003_receive {
    public static void main(String[] args) throws IOException {
        //创建MulticastSocket对象（快递公司对象）为组播对象
        MulticastSocket socket = new MulticastSocket(8888);
        InetAddress address = InetAddress.getByName("224.0.0.255"); // 组播地址

        socket.joinGroup(address);
        byte[] data = new byte[1024];
        DatagramPacket packet = new DatagramPacket(data, data.length, address, 8888);

        socket.receive(packet);

        //获取数据
        String message = new String(packet.getData(), 0, packet.getLength());
        String ip = packet.getAddress().getHostAddress();
        int port = packet.getPort();

        System.out.println("收到数据：" + message + "，来自：" + ip + ":" + port);
        socket.close();//释放资源

    }
}
