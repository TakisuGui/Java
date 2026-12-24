package IO_stream._4_byte_stream;

import java.io.FileInputStream;
import java.io.InputStream;

public class test {
    public static void main(String[] args) throws Exception {
        // 1、创建文件字节输入流管道，与源文件接通。
        // InputStream is = new FileInputStream(new File("file-io-app\\src\\itheima01.txt"));
        // 简化写法：推荐使用。
        InputStream is = new FileInputStream("C:\\java\\grammar\\File\\_4_byte_stream\\aa.txt");

        // 2、开始读取文件的字节数据。
        int b1 = is.read();
        System.out.println((char)b1);

        int b2 = is.read();
        System.out.println((char) b2);

        // 3、使用循环改造上述代码
        int b; // 用于记住读取的字节。
        while ((b = is.read()) != -1){
            System.out.print((char) b);
        }

        is.close();
    }
}
