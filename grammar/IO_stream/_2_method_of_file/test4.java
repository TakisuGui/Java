package IO_stream._2_method_of_file;

import java.io.File;

public class test4 {
    public static void searchFile(File dir, String fileName){
        // 1、把非法的情况都拦截住
        if(dir == null || !dir.exists() || dir.isFile()) return;


        // 2、dir不是null,存在,一定是目录对象。
        // 获取当前目录下的全部一级文件对象。
        File[] files = dir.listFiles();

        // 3、判断当前目录下是否存在一级文件对象，以及是否可以拿到一级文件对象。
        if(files != null && files.length > 0){
            // 4、遍历全部一级文件对象。
            for (File f : files) {
                // 5、判断文件是否是文件，还是文件夹
                if(f.isFile()){
                    // 是文件，判断这个文件名是否是我们要找的
                    if(f.getName().contains(fileName)){
                        System.out.println("找到了：" + f.getAbsolutePath());
                    }
                }else {
                    // 是文件夹，继续重复这个过程
                    searchFile(f, fileName);
                }
            }
        }
    }


    public static void deleteDir(File dir) {
        // 如果传入的是文件，直接删除并返回
        if (dir.isFile()) {
            dir.delete();
            return;
        }

        // 1、dir存在且是文件夹。拿里面的一级文件对象
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }

        if (files.length == 0) {
            dir.delete();
            return;
        }

        // 2、这是一个有内容的文件夹，干掉里面的内容，再干掉自己。
        for (File file : files) {
            if (file.isFile()) {
                file.delete();
            } else {
                deleteDir(file);
            }
        }
        dir.delete();
    }
}
