package network_communication._7_tcp4;

import java.io.DataInputStream;
import java.io.InputStream;
import java.net.Socket;

public class Client_read extends Thread{

    private Socket socket;
    public Client_read(Socket socket)
    {
        this.socket=socket;
    }

    @Override
    public void run() {
        try {
            InputStream is=socket.getInputStream();
            DataInputStream dis= new DataInputStream(is);
            while(true)
            {
                try {
                    String msg=dis.readUTF();
                    System.out.println(msg);
                } catch (Exception e) {
                    System.out.println(socket.getRemoteSocketAddress() + "自己下线");
                    dis.close();
                    socket.close();
                    Server.online_Sockets.remove(socket);
                    break;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
