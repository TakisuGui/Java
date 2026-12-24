package File._4_byte_stream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class test2 {
    public static void main(String[] args) throws IOException {
        InputStream fl= new FileInputStream("grammar\\File\\_4_byte_stream\\aa.txt");

        byte[] buffer=new byte[3];
        int len=fl.read(buffer);
        String rs=new String(buffer);
        System.out.println(rs+" "+len);

        // 读取多少 倒出多少
        len=fl.read(buffer);
        String rs2=new String(buffer,0,len);
        System.out.println(rs2+" "+len);

        len=fl.read(buffer);
        System.out.println(len);
        // 读取完毕返回 -1
        fl.close();


        InputStream fl2= new FileInputStream("grammar\\File\\_4_byte_stream\\bb,.txt");
        byte[] buffer2=new byte[3];
        int len2;
        while ((len2=fl2.read(buffer2))!=-1)
        {
            String rs3=new String(buffer2,0,len2);
            System.out.println(rs3+" "+len2);
        }
        fl2.close();
    }
}
