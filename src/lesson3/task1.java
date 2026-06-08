package lesson3;


import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

/**
 * task1.
 *
 * @author shabdanbek.m
 * Date: 01.06.2026
 */
public class task1 {

    public static void main(String[] args) {
        System.out.println("Enter two numbers:");
        Scanner sc1 = new Scanner(System.in);

        int a = sc1.nextInt(); // 4

        int b = sc1.nextInt(); // 4
// 1 вариант
        if (a > b) {
            System.out.println(a);
        } else {
//            ..../
            if (a == b) {
                System.out.println("Оба числа равны");
            } else {
                System.out.println(b);
            }
        }

        // вариант 2

        if (a > b) {
            System.out.println(a);
        } else if (a == b) {
            System.out.println("оба числа равны");
        } else {
            System.out.println(b);
        }


    }
}
