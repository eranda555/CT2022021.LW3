package Q7;

import java.util.Scanner;
public class Q7 {
    public static int countDigits(int number) {
        return String.valueOf(number).length();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int num;

        do {
            System.out.print("Enter a number: ");
            num = input.nextInt();

            if (num >= 0) {
                System.out.println("Digits: " + countDigits(num));
            }

        } while (num >= 0);
    }
}
