package lesson6;


import java.util.Random;

/**
 * taskNumberSearch.
 *
 * @author shabdanbek.m
 * Date: 05.06.2026
 */
public class taskNumberSearch {

    public static void main(String[] args ) {
        System.out.println("Мaссив: ");

        Random r = new Random();

        int[] array = {1, 2, 3, 4, 5, 6};
        boolean[] arrayb = {true, false,true, false};
        char[] carray = {'3', '2'};

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        System.out.println();

        boolean found = false;

        // 1 2 3 2 4 1
        //         ^ ^
        //         i
        // i < array.length - 1 to avoid ArrayIndexOutOfBounds

        for(int i = 0; i < array.length - 1; i++) {
            if (array[i] == array[i + 1]) {
                found = true;
                System.out.println("found: " + array[i]);
                break;
            }
        }

        if (!found) {
            System.out.println("not found");
        }

    }
}
