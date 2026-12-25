package IO_stream._8_transfrom_stream;

import java.io.*;

public class test2_OutputStreaWriter {
    public static void main(String[] args) {
        // 指定写出去的字符编码。
        try (
                // 1、创建一个文件字节输出流
                OutputStream os = new FileOutputStream("grammar\\IO_stream\\_8_transfrom_stream\\aaa.txt");
                // 2、把原始的字节输出流，按照指定的字符集编码转换成字符输出流。
                Writer osw = new OutputStreamWriter(os, "GBK");
                // 3、把字符输出流包装成缓冲字符输出流
                BufferedWriter bw = new BufferedWriter(osw);
        ) {
            bw.write("我是abc");
            bw.write("我你123");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
