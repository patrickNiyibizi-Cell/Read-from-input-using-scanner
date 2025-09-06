import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
                // Create a Scanner object to read input from the keyboard
                Scanner scanner = new Scanner(System.in);

                // Prompt the user for input
                System.out.println("Enter your full name:");

                // Read the entire line of input and store it in a String variable
                String fullName = scanner.next();

                // Print the name that was entered
                System.out.println("Hello, " + fullName + "!");

                // Close the scanner to release system resources
                scanner.close();
            }

}