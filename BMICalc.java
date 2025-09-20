import java.util.Scanner;

public class BMICalc {

    private static final Scanner input = new Scanner(System.in);
   
    public static void main(String[] args) {
        System.out.println("==== BMI Calculator ====");

        // Read weight and height 
        double weight = readPositiveDouble("1.Enter your weight in kg: ");
        double heightCm = readPositiveDouble("2.Enter your height in cm: ");

        // Calculate BMI
        double heightM = heightCm / 100.0;
        double bmi = weight / (heightM * heightM);

        bmi = Math.round(bmi * 100.0) / 100.0; 

        // Print result
        System.out.println("Your BMI is: " + bmi);
        System.out.println("Your Health Status is " + BMICategory(bmi));

    }

    // Method to read a positive double from the user
    private static double readPositiveDouble(String message) {
        double value;
        do {
            System.out.print(message);
            String userInput = input.nextLine(); 
            try {
                value = Double.parseDouble(userInput);
                if (value <= 0) {
                    System.out.println("Value must be a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter numeric values only.");
                value = -1; 
            }
        } while (value <= 0);
        return value;
    }

    // Method to classify BMI
    private static String BMICategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 25.0) return "Normal weight";
        else if (bmi < 30.0) return "Overweight";
        else if (bmi < 35.0) return "Obesity (Class 1)";
        else if (bmi < 40.0) return "Obesity (Class 2)";
        else return "Extreme Obesity (Class 3)";
    }
}
