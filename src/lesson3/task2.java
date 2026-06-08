package lesson3;


import java.util.Scanner;

/**
 * task2.
 *
 * @author shabdanbek.m
 * Date: 01.06.2026
 */
public class task2 {

    public static void main(String[] args ){
        System.out.println("Enter 3 numbers");

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        //
//        if (a > b) {5

        // && -- И and a * b -- 1 * 1 = 1(true), 1 * 0 = 0 (false), 0 * 1 = false,
        // || -- или

        if (a > b && a > c) {
            System.out.println(a);
        } else if (b > a && b > c) {
            System.out.println(b);
        } else {
            System.out.println(c);
        }

    }
}
