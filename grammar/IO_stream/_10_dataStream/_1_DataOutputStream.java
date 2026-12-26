package IO_stream._10_dataStream;

import java.io.*;

public class _1_DataOutputStream {
    public static void main(String[] args) {
        try (
                // 1、创建一个数据输出流包装低级的字节输出流
                DataOutputStream dos =
                        new DataOutputStream(new FileOutputStream("io-app2/src/itheima10out.txt"));
        ){
            dos.writeInt(97);
            dos.writeDouble(99.5);
            dos.writeBoolean(true);
            dos.writeUTF("二三四五");
            // 会同时写入数据和其类型

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
