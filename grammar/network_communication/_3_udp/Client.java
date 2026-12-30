package network_communication._3_udp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception{
        // 创建客户端对象
        DatagramSocket Socket=new DatagramSocket();


        Scanner sc=new Scanner(System.in);
        DatagramPacket packet= null;
        while (true) {
            System.out.println("发送");
            String msg=sc.nextLine();

            if("exit".equals(msg)) {
                System.out.println("已退出");
                break;
            }

            byte[] bytes=msg.getBytes();
            packet = new DatagramPacket(bytes,bytes.length,
                    InetAddress.getLocalHost(),6666);

            Socket.send(packet);
        }

        Socket.close();
    }
}
