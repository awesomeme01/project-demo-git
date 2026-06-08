package lesson6;


import java.util.Scanner;

/**
 * task1.
 *
 * @author shabdanbek.m
 * Date: 04.06.2026
 */
public class task1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);

        int n = 10;
        Integer n1 = 10;


        while (true){
            String st = sc.nextLine();
            if (st == "Стоп") { // не надежна
                break;
            }

            if (!st.equals("Стоп")) { // надежна для String, и других типов с большой буквы(ссылочные)
                break;
            }
            System.out.println();
        }

        // == для примитивов
        // .equals() для ссылочных типо(те которые с большой буквы)
    }

}
