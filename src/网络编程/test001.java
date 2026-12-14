package 网络编程;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**/
public class test001 {
    static void main(String[] args) throws UnknownHostException {
        //获取InetAddress对象


        InetAddress address = InetAddress.getByName("gsw");
        System.out.println(address);

        String name = address.getHostName();//获取主机名
        System.out.println(name);//gsw
        String ip = address.getHostAddress();//获取主机IP地址
        System.out.println(ip);//172.26.208.1
    }


}
