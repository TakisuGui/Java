package IO_stream._7_bufferedStream;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Reader;

public class test2_in {
    public static void main(String[] args) {
        try (
                Reader fr = new FileReader("grammar\\IO_stream\\_7_bufferedinputStream\\aaa.txt");
                // 创建一个字符缓冲输入流包装原始的字符输入流
                BufferedReader br = new BufferedReader(fr);
        ) {
//            char[] buffer = new char[3];
//            int len;
//            while ((len = br.read(buffer)) != -1) {
//                System.out.print(new String(buffer, 0, len));
//            }


//            System.out.println(br.readLine());
//            System.out.println(br.readLine());
//            System.out.println(br.readLine());
//            System.out.println(br.readLine());

            String line;
            while ((line=br.readLine())!=null)
            {
                System.out.println(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
