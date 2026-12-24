package IO_stream._5_resourse;

// 若中间出现异常 会直接阶段 后续文件未关闭

import java.io.*;

public class test1_try_finally {
    public static void main(String[] args) throws FileNotFoundException {
        // 1、创建一个字节输入流管道与源文件接通
        InputStream is = new FileInputStream("D:/resource/meinv.png");
        // 2、创建一个字节输出流管道与目标文件接通。
        OutputStream os = new FileOutputStream("C:/data/meinv.png");

        try {

            // 3、创建一个字节数组，负责转移字节数据。
            byte[] buffer = new byte[1024]; // 1KB.
            // 4、从字节输入流中读取字节数据，写出去到字节输出流中。读多少写出去多少。
            int len; // 记住每次读取了多少个字节。
            while ((len = is.read(buffer)) != -1){
                os.write(buffer, 0, len);
            }

        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
        finally
        {
            if(os!=null) try {
                os.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if(is!=null) try {
                is.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
