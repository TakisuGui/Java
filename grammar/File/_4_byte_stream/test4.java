package File._4_byte_stream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class test4 {
    public static void main() throws IOException {
        // 覆盖管道
//        OutputStream os=new FileOutputStream("grammar\\File\\_4_byte_stream\\cc.txt");

        // 追加管道
        OutputStream os=new FileOutputStream("grammar\\File\\_4_byte_stream\\cc.txt",true);

        // 会先清空内容
        os.write(67);
        os.write('b');

        byte[] bytes= "真的假的".getBytes();
        os.write(bytes);

        os.write(bytes,0,6);

        os.write("\r\n".getBytes());

        os.close();
    }
}
