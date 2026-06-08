package lesson4;


import java.util.Scanner;

/**
 * task1.
 *
 * @author shabdanbek.m
 * Date: 02.06.2026
 */
public class task1 {

    public static void main(String[] args) {
        System.out.println("enter two numbers");

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a);
        } else {
            System.out.println(b);
        }

        System.out.println(a > b ? a : b);
        System.out.println(Math.max(a, b));
    }

}
