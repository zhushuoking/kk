package 网络编程.聊天室;
/*接收端*/
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class receive {
    static void main(String[] args) throws IOException {

        //1创建DatagramSocket对象
        DatagramSocket socket = new DatagramSocket(8888);
        byte[] data = new byte[1024];
       while(true){


           //创建数据包对象

           DatagramPacket dp = new DatagramPacket(data, data.length);
           socket.receive(dp);
           InetAddress address = dp.getAddress();//获取地址
           int port = dp.getPort();//获取端口
           byte[] data1 = dp.getData();//获取数据
           String str = new String(data1, 0, dp.getLength());//将数据转换为字符串
           System.out.println(address.getHostAddress() + ":" + port + "说:" + str);
           if(str.equals("exit")){
               break;
           }

       }

        socket.close();//释放资源

    }


}
