import java.util.Scanner;

public class HeightConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input height in centimeters
        System.out.print("Enter your height in cm: ");
        double cm = sc.nextDouble();

        // Convert to total inches
        double totalInches = cm / 2.54;

        // Calculate feet and remaining inches
        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        // Output results
        System.out.println("Your Height in cm is " + cm +
                           " while in feet is " + feet +
                           " and inches is " + inches);
        
        sc.close();
    }
}