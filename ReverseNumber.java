import java.util.Scanner;

public class ReverseNumber {

    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);

        // Take number input
        System.out.print("Enter a Number: ");
        int Number = Scanner.nextInt();

        int ReversedNumber = 0;

        // Loop to break number into digits and reverse
        while (Number != 0) {
            int Digit = Number % 10; // get last digit
            ReversedNumber = ReversedNumber * 10 + Digit;
            Number = Number / 10; // remove last digit
        }

        // Print reversed number
        System.out.println("Reversed number is: " + ReversedNumber);

        Scanner.close();
    }
}
