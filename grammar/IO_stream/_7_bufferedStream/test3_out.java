package IO_stream._7_bufferedStream;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Writer;

public class test3_out {
    public static void main(String[] args) {
        try (
                Writer fw = new FileWriter("C:\\java\\grammar\\IO_stream\\_7_bufferedStream\\aaa.txt", true);
                // 创建一个字符缓冲输出流管道包装原始的字符输出流
                BufferedWriter bw = new BufferedWriter(fw);
        ) {

            bw.write('a');
            bw.write(97);
            bw.write('晶');
            bw.newLine();

            bw.write("氢氦锂铍硼abc");
            bw.newLine();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
