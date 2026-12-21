package 网络编程;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

/*tcp链接：
客户端：
* 1，创建客户端的Socket对象（Socket）与指定服务器端连接
* 2，获取输出流，写数据
* 3，释放资源

服务器端：
* 1，创建服务器ServerSocket对象，并绑定端口号
* 2，监听客户端返回Socket对象
* 3，获取输入流读数据并把数据显示在控制台
* 4，释放资源
*/
public class Tcp_001_set {
    public static void main(String[] args) throws IOException {

        //1，创建客户端的Socket对象（Socket）与指定服务器端连接
        //细节：在创建对象的同时会链接服务器，如果连不上代码会报错
        Socket socket = new Socket("localhost", 8888);//创建客户端的Socket对象（Socket）与指定服务器端连接

        //2，可以从链接通道中获取输出流
        OutputStream os = socket.getOutputStream();

        //3，写数据
        os.write("hello server".getBytes());

        //关闭资源
        os.close();
        socket.close();
    }
}
