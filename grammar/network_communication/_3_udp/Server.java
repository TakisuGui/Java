package network_communication._3_udp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
    public static void main(String[] args) throws Exception{

        System.out.println("服务端开始接收");

        DatagramSocket socket=new DatagramSocket(6666);

        byte[] buffer=new byte[1024*64];
        DatagramPacket packet=new DatagramPacket(buffer,buffer.length);


        while (true) {
            socket.receive(packet);
            int len= packet.getLength();
            String rs= new String(buffer,0,len);
            System.out.println("从"+packet.getAddress()+"客户端接受"+rs);
            System.out.println("客户端端口是"+packet.getPort());
            System.out.println("服务端接受完毕");
        }
    }
}
