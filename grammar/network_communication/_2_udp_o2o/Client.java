package network_communication._2_udp_o2o;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
    public static void main(String[] args) throws Exception{
        // 创建客户端对象
        DatagramSocket Socket=new DatagramSocket(7777);

        // 创建数据包对象 封装要发出的数据

        //     public DatagramPacket(byte[] buf, int length,
        //                          InetAddress address, int port)
//        参数一：封装要发出去的数据。
//        参数二：发送出去的数据大小（字节个数）
//        参数三：服务端的IP地址（找到服务端主机）
//        参数四：服务端程序的端口。

        byte[] bytes="114514".getBytes();
        DatagramPacket packet=new DatagramPacket(bytes,bytes.length,
                InetAddress.getLocalHost(),6666);

        // 正式发送
        Socket.send(packet);
        System.out.println("客户端发送完毕");
        Socket.close();
    }
}
