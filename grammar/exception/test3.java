package exception;

import java.util.Scanner;

public class test3 {
    public static void main(String[] args) {
        // 需求：调用一个方法，让用户输入一个合适的价格返回为止。
        // 尝试修复
        while (true) {
            try {
                System.out.println(getMoney());
                break;
            } catch (Exception e) {
                System.out.println("请您输入合法的数字！！");
            }
        }
    }

    public static double getMoney() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请您输入合适的价格：");
            double money = sc.nextDouble();
            if (money >= 0) {
                return money;
            } else {
                System.out.println("您输入的价格是不合适的！");
            }
        }
    }
}


//finally 什么时候生效/执行？
//
//   1     try 块正常执行完（没有异常）
//         → 执行完 try 里的代码，接着执行 finally，然后继续往下走。
//
//   2     try 块抛出了异常，且被 catch 捕获
//         → 执行 catch 里的代码，然后执行 finally。
//
//   3     try 块抛出了异常，但没有被 catch 捕获（或者 catch 里又抛了新异常）
//         → 在执行异常向上抛出之前，依然会先执行 finally。
//
//   4     try 或 catch 里面有 return、break、continue
//         → 在真正返回/跳出之前，会先执行 finally，然后再真正 return/break。
//
//         只有一种情况不执行：
//         → 在 try 或 catch 里调用了 System.exit(0) 直接退出 JVM，finally 不会执行。
