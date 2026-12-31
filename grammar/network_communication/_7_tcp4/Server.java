package network_communication._7_tcp4;

import network_communication._6_tcp3.ServerReaderThread;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Server {
    public static List<Socket> online_Sockets=new ArrayList<>();
    public static void main(String[] args) throws Exception {
        // 1、创建ServerSocket的对象，同时为服务端注册端口。
        ServerSocket serverSocket = new ServerSocket(8888);

        // 2、使用serverSocket对象，调用一个accept方法，等待客户端的连接请求
        Socket socket = null;
        while (true) {
            socket = serverSocket.accept();
            online_Sockets.add(socket);
            System.out.println(socket.getRemoteSocketAddress() + "上线了");

            // 创建子线程
            new ServerReaderThread(socket).start();
        }

    }
}
