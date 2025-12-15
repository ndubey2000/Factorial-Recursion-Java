import java.util.Scanner;

public class FactorialRecursion {

    // Recursive method to calculate factorial
    static long factorial(int n) {
        // Edge case: factorial of 0 is 1
        if (n == 0) {
            return 1;
        }
        // If number is negative
        if (n < 0) {
            return -1;
        }
        // Recursive call
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        long result = factorial(num);

        if (result == -1) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            System.out.println("Factorial of " + num + " is: " + result);
        }

        sc.close();
    }
}
