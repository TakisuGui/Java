package network_communication._1_InetAddress;

import java.net.InetAddress;

public class test1 {
    static void main() throws Exception {
        // 获取本机ip地址对象
        InetAddress ip1=InetAddress.getLocalHost();
        System.out.println(ip1.getHostName());
        System.out.println(ip1.getHostAddress());


        // 获取指定ip域名地址对象
        InetAddress ip2=InetAddress.getByName("www.bilibili.com");
        System.out.println(ip2.getHostName());
        System.out.println(ip2.getHostAddress());

        System.out.println(ip2.isReachable(6000)); // 6000ms內能否联通

    }
}
