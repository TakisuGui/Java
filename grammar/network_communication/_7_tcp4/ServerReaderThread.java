package network_communication._7_tcp4;

import java.io.*;
import java.net.Socket;

public class ServerReaderThread extends Thread {
    private Socket socket;
    public ServerReaderThread(Socket socket)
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

                    Sendmessadetoall(msg);
                } catch (Exception e) {
                    System.out.println(socket.getRemoteSocketAddress() + "下线");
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

    private void Sendmessadetoall(String msg) throws Exception {
        // 发送给所有在线socket
        for (Socket onlineSocket : Server.online_Sockets) {
            OutputStream os = onlineSocket.getOutputStream();
            DataOutputStream dos=new DataOutputStream(os);
            dos.writeUTF(msg);
            dos.flush();
        }
    }
}
