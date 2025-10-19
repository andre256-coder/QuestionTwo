

package andre.concavelengthvalidator;
import java.util.Scanner;

public class ConcaveLengthValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter object distance u (cm): ");
        double u = -scanner.nextDouble(); // Always negative for concave mirrors

        System.out.print("Enter image distance v (cm): ");
        double v = scanner.nextDouble(); // Positive for real images

        double f = 1 / ((1 / v) + (1 / u));

        System.out.printf("Calculated focal length: %.2f cm%n", f);

        if (f >= 21.0 && f <= 25.0) {
            System.out.println("Mirror is acceptable.");
        } else {
            System.out.println("Mirror is NOT acceptable.");
        }
    }
}
