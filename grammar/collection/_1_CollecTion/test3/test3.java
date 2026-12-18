package collection._1_CollecTion.test3;

import java.util.ArrayList;
import java.util.Collection;

public class test3 {
    public static void main(String[] args) {
        // 1、创建一个集合容器负责存储多部电影对象。
        Collection<Movie> movies = new ArrayList<>();
        movies.add(new Movie("肖申克的救赎", 9.7, "罗宾斯"));
        movies.add(new Movie("霸王别姬", 9.6, "张国荣、张丰毅"));
        movies.add(new Movie("阿甘正传", 9.5, "汤姆·汉克斯")); // 演员信息被右键菜单遮挡，此处按常规内容补全
        System.out.println(movies);

        for (Movie movie : movies) {
            System.out.println("电影名: " + movie.getName());
            System.out.println("评分: " + movie.getScore());
            System.out.println("主演: " + movie.getActor());
            System.out.println("-------------------");
        }
    }
}
