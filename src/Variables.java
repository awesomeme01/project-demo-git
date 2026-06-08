import java.util.Scanner;

/**
 * Variables.
 *
 * @author shabdanbek.m
 * Date: 26.05.2026
 */
public class Variables {

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in); // читатель

        System.out.println("Enter value");
        String st = sc.nextLine();

        System.out.println(st);

        System.out.println("Enter value 2");

        String st2 = sc.next();

        System.out.println(st2);
    }

}
