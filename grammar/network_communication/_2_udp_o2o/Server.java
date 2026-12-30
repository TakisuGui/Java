package network_communication._2_udp_o2o;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
    public static void main(String[] args) throws Exception{

        System.out.println("服务端开始接收");
        // 创建服务端对象
        DatagramSocket socket=new DatagramSocket(6666); //必须有参构造

        byte[] buffer=new byte[1024*64];
        DatagramPacket packet=new DatagramPacket(buffer,buffer.length);

        // 接收
        socket.receive(packet);
        int len= packet.getLength();
        String rs= new String(buffer,0,len);
        System.out.println("从"+packet.getAddress()+"客户端接受"+rs);
        System.out.println("客户端端口是"+packet.getPort());
        System.out.println("服务端接受完毕");
        socket.close();
    }
}
