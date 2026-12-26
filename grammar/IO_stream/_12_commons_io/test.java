package IO_stream._12_commons_io;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class test {
    public static void main(String[] args) throws IOException {
        try {
            // 参数需要是 File 对象，不能直接传 String
            File src = new File("grammar/IO_stream/_8_transfrom_stream/aaa.txt");
            File dest = new File("grammar/IO_stream/_8_transfrom_stream/aaa_copy.txt");

            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Java提供的原生的一行代码搞定很多事情
        // Files.copy(Path.of("io-app2\\src\\itheima01.txt"), Path.of("io-app2\\src\\b.txt"));
        System.out.println(Files.readString(Path.of("io-app2\\src\\itheima01.txt")));
    }
}

//FileUtils类提供的部分方法
//
//public static void copyFile(File srcFile, File destFile) —— 复制文件。
//
//public static void copyDirectory(File srcDir, File destDir) —— 复制文件夹
//
//public static void deleteDirectory(File directory) —— 删除文件夹
//
//public static String readFileToString(File file, String encoding) —— 读数据
//
//public static void writeStringToFile(File file, String data, String charname, boolean append) —— 写数据
//
//IOUtils类提供的部分方法
//
//public static int copy(InputStream inputStream, OutputStream outputStream) —— 复制文件。
//
//public static int copy(Reader reader, Writer writer) —— 复制文件。
//
//public static void write(String data, OutputStream output, String charsetName) —— 写数据
