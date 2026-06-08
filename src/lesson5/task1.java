package lesson5;

import java.util.Scanner;

/**
 * task1.
 *
 * @author shabdanbek.m
 * Date: 03.06.2026
 */
public class task1 {

    public static void main(String[] args ){
        // Принимаем int от пользака

        // перебираем каждое цифру в цикле
        // сравниваем с предыдущим числом которое мы смотрели
        // если они похожи/ два рядом похожие -
        //        тогда запоминаем то что в числе есть два одинаковых
        //        и выходим из цикла командой break;
        // PS: выходим потому что нет смысла дальше смотреть

        // выводим да если нашли
        // нет если не нашли

        Scanner sc = new Scanner(System.in);

        // Shabdan -> {'S', 'h', 'a', 'b', 'd'...}
        // 123124
        //     ^|
        
        int n = sc.nextInt();
        int lastProcessedDigit = -1;
        boolean sameDigitExists = false;
        
        while (n > 0) { // exit condition
            // есть ли одинаковые цифры
            int currentDigit = n % 10;
            if (lastProcessedDigit == currentDigit) {
                sameDigitExists = true;
                break;
            }

            // действие необходимое для след шага (итерации)
            lastProcessedDigit = currentDigit;
            n = n / 10; // избавиться от последней цифры
        }

        if (sameDigitExists) {
            System.out.println("ДА");
        } else {
            System.out.println("NO");
        }



    }
}
