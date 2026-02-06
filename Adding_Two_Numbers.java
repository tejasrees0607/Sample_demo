import java.util.Scanner; // Import the Scanner class to read input

public class AddNumbers {
    public static void main(String[] args) {
        // Create a Scanner object to read input from System.in
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number:");
        // Read the first number from the user
        int num1 = scanner.nextInt();

        System.out.println("Enter the second number:");
        // Read the second number from the user
        int num2 = scanner.nextInt();

        // Calculate the sum
        int sum = num1 + num2;

        // Print the result
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);

        // Close the scanner
        scanner.close();
    }
}

