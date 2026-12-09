package test;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[10];

        for (int i = 0; i < 10; i++) {
            a[i] = scanner.nextInt();
        }

        System.out.print("原来数组：");
        for (int i = 0; i < 10; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            int temp = a[i];
            a[i] = a[9 - i];
            a[9 - i] = temp;
        }

        System.out.print("对换后数组：");
        for (int i = 0; i < 10; i++) {
            System.out.print(a[i]);
            if (i < 9) {
                System.out.print(" ");
            }
        }
    }
}