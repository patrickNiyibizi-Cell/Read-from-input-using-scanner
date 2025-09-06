import java.util.Scanner;

public class Intro {
    public static void main(String[] args) {
        /*
        String name = "Java";
        System.out.println("Hello, " + name +"! Welcome to the Java learning.");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the price1: ");
        String price1Str = scanner.nextLine();
        System.out.println("Enter the price2: ");
        String price2Str = scanner.nextLine();

        int price1 = Integer.parseInt(price1Str);
        int price2 = Integer.parseInt(price2Str);
        int sum = price1 + price2;

        System.out.println("Hello, " + name +" I earned "+ sum + " in this week");
        scanner.close();

         */

        Scanner scanner = new Scanner(System.in);
        int num1 = 0;//Initialize a variable outside the loop to access later
        int num2 = 0;
        boolean validInput = false;
        //Loop for the first number
        while (!validInput) {
            System.out.print("Enter your first choice:");
            try {
                //Read in put as string first
            String input = scanner.nextLine();
            //Parse String to integer
            num1 = Integer.parseInt(input);

            validInput = true;// Set to true if input successful
            }catch (NumberFormatException e){
                //This block run if parseInt fails
                System.out.println("Invalid input for your first  choice.");
            }
        }
        validInput = false; //Reset for the second number
        while (!validInput) {
            System.out.print("Enter your second choice:");
            try {
            String input = scanner.nextLine();
            num2 = Integer.parseInt(input);
            validInput = true;
            }catch (NumberFormatException e){
                System.out.println("Invalid input for your second choice.");
            }
        }
        int sum = num1 + num2;
        System.out.println("The sum is: " + sum);
        scanner.close();
    }
}
