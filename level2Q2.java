import java.util.Scanner;

public class TriangleAreaConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base in cm: ");
        double baseCm = sc.nextDouble();

        System.out.print("Enter height in cm: ");
        double heightCm = sc.nextDouble();

        // Area in square centimeters
        double areaSqCm = 0.5 * baseCm * heightCm;

        // Convert square cm to square inches
        double areaSqIn = areaSqCm / (2.54 * 2.54);

        System.out.println("The Area of the triangle in sq cm is " + areaSqCm);
        System.out.println("The Area of the triangle in sq in is " + areaSqIn);

        sc.close();
    }
}