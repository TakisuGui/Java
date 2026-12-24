package File._4_byte_stream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class test4 {
    public static void main() throws IOException {
        OutputStream os=new FileOutputStream("grammar\\File\\_4_byte_stream\\cc.txt");

        os.write(67);
        os.write('b');

        os.close();
    }
}
