package lesson3;


import java.util.Scanner;

/**
 * switch1.
 *
 * @author shabdanbek.m
 * Date: 01.06.2026
 */
public class switch1 {

    public static void main(String [] args) {
        System.out.println("enter a number of the month");

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();

//        if (m == 1){
//            System.out.println("Январьь");
//
//        }
//        else if (m == 2){
//            System.out.println("");
//
//        }
//        else if (m == 3){
//            System.out.println("");
//
//        }
//        else if (m == 4){
//            System.out.println("");
//
//        }
//        else if (m == 5){
//            System.out.println("");
//
//        }
//        else if (m == 6){
//            System.out.println("");
//
//        }
//        else if (m == 7){
//            System.out.println("");
//
//        }
//        else if (m == 8){
//            System.out.println("");
//
//        }
//        else if (m == 9){
//            System.out.println("");
//
//        }

        //int, double,

        if (m > 0 || m == 0) {
            System.out.println("M >= 0");
        }

        switch (m) {
            case 1, 2, 3: System.out.println(); break;
        }

    }
}
