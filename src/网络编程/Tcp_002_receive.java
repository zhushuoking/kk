package 网络编程;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

/*服务器端*/
public class Tcp_002_receive {
    public static void main(String[] args) throws IOException {
        //创建服务器端的Socket对象（ServerSocket）
        ServerSocket ss = new ServerSocket(8888);//绑定端口号要与客户端一致

        //监听客户端的链接
        Socket socket = ss.accept();

        //读取数据
        InputStream is = socket.getInputStream();
        int b;
        while ((b = is.read()) != -1) {
            System.out.print((char) b);
        }

        //关闭资源

        socket.close();
        is.close();
        ss.close();

    }
}
