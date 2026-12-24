package IO_stream._4_byte_stream;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

public class test3 {
    public static void main(String[] args) throws Exception {
        // 1、一次性读取完文件的全部字节到一个字节数组中去。
        // 创建一个字节输入流管道与源文件接通
        InputStream is = new FileInputStream("C:\\java\\grammar\\File\\_4_byte_stream\\bb,.txt");

        // 2、准备一个字节数组，大小与文件的大小正好一样大。
        File f = new File("C:\\java\\grammar\\File\\_4_byte_stream\\bb,.txt");
        long size = f.length();
        byte[] buffer = new byte[(int) size];

        int len = is.read(buffer);
        System.out.println(new String(buffer));
        System.out.println(size);


        byte[] buffer2 = is.readAllBytes();
        System.out.println(new String(buffer2));
        // 可能文件过大 内存溢出
    }

}
