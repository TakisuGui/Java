package IO_stream._9_printStream;

import java.io.*;

public class test1 {
    public static void main(String[] args) {
        try (
                // 自带包装缓冲流
//                PrintStream ps=new PrintStream("io-app2/src/itheima08out.txt","GBK");
                PrintStream ps = new PrintStream("io-app2/src/itheima08out.txt");

//                PrintWriter ps = new PrintWriter(new FileOutputStream("io-app2/src/itheima08.txt",true));
        ){
            ps.println(97);
            ps.println('a');
            ps.println("我abc");
            ps.println(true);
            ps.println(99.5);
            // 和sout 是同一个方法
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
