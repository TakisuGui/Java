package IO_stream._6_Character_Stream;

import java.io.FileWriter;
import java.io.Writer;

public class test2 {
    public static void main(String[] args) {
        try (
                // 0、创建一个文件字符输出流管道与目标文件接通。
//                Writer fw = new FileWriter("grammar\\IO_stream\\_6_Character_Stream\\q.txt")
                Writer fw = new FileWriter("grammar\\IO_stream\\_6_Character_Stream\\q.txt",true);
        ) {
            // 1、public void write(int c):写一个字符出去
            fw.write('a');
            fw.write(97);
            fw.write('晶'); // 写一个字符出去
            fw.write("\r\n");

            // 2、public void write(String c)写一个字符串出去
            fw.write("一二三四五abc");

            // 3、public void write(String c ,int pos ,int len):写字符串的一部分出去
            fw.write("一二三四五abc", 0, 5);

            // 4、public void write(char[] buffer):写一个字符数组出去
            char[] buffer = {'三', '五', 'a', 'b', 'c'};
            fw.write(buffer);

            // 5、public void write(char[] buffer ,int pos ,int len):写字符数组的一部分出去
            fw.write(buffer, 0, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 写入时不会直接写入 会先放入缓存区
    // 可以用flush() 刷新进行写入 还可以继续使用
    // 也会在close()后写入 其会进行一个flush()操作
}
