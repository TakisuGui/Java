package IO_stream._2_method_of_file;

import java.io.File;

public class test3_ {
    public static void main(String[] args) throws Exception {
        // 1、public boolean createNewFile(): 创建一个新文件（文件内容为空），创建成功返回true,反之。
        File f1 = new File("D:/resource/itheima2.txt");
        System.out.println(f1.createNewFile());

        // 2、public boolean mkdir(): 用于创建文件夹，注意：只能创建一级文件夹
        File f2 = new File("D:/resource/aaa");
        System.out.println(f2.mkdir());

        // 3、public boolean mkdirs(): 用于创建文件夹，注意：可以创建多级文件夹
        File f3 = new File("D:/resource/bbb/ccc/ddd/eee/fff/ggg");
        System.out.println(f3.mkdirs());

        // 3、public boolean delete(): 删除文件，或者空文件，注意：不能删除非空文件夹。
        System.out.println(f1.delete());
        System.out.println(f2.delete());
        File f4 = new File("D:/resource");
        System.out.println(f4.delete());


        File f11 = new File("D:\\course\\待研发内容");
        String[] names = f11.list();
        for (String name : names) {
            System.out.println(name);
        }

        // 2、public File[] listFiles(): 获取当前目录下所有的"一级文件对象"到一个文件对象数组中。
        File[] files = f11.listFiles();
        for (File file : files) {
            System.out.println(file.getAbsolutePath());
        }
    }
}
