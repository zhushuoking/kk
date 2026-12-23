package 网络编程;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

/*服务器端*/
public class practice001_s {
    public static void main(String[] args) throws IOException {
        //创建服务器端ServerSocket对象
        ServerSocket serverSocket = new ServerSocket(8888);

        //等待客户端连接
        Socket accept = serverSocket.accept();
        //接收客户端数据

        InputStreamReader isr = new InputStreamReader(accept.getInputStream());
        int b;


        while ((b = isr.read()) != -1) {
                System.out.print((char) b);
        }



        accept.close();
        serverSocket.close();

    }
}
