
package andre.forloop;

import java.util.Scanner;

public class ForLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double interestRate = 0.05;

        System.out.print("Enter number of teachers: ");
        int count = scanner.nextInt();

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter principal amount for teacher " + i + ": ");
            double principal = scanner.nextDouble();

            System.out.print("Enter investment period in years: ");
            int years = scanner.nextInt();

            double investmentValue = principal * Math.pow(1 + interestRate, years);
            System.out.printf("Teacher %d's investment after %d years: %.2f UGX%n", i, years, investmentValue);
        }
    }
}
