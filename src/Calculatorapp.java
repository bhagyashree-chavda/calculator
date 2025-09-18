import java.util.Scanner;

public class Calculatorapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("calculator  ");

        while(true){
            System.out.println("Enter operation ");
            String operation = scanner.next();
            if(operation.equalsIgnoreCase("exit"))
            {
                System.out.println("Operation exit");
                break;
            }
        System.out.println("Enter frist number");

            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Try again.");
                scanner.next();
            }
            double num1 = scanner.nextDouble();

            System.out.print("Enter second number: ");
            while (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Try again.");
                scanner.next();
            }
            double num2 = scanner.nextDouble();

            double result = 0;
            boolean valid = true;

            switch (operation)
                {
                    case "+":
                        result = num1 + num2;
                        break;
                    case "-":
                        result = num1 - num2;
                        break;
                    case "*":
                        result = num1 * num2;
                        break;
                    case "/":
                        if (num2 == 0) {
                            System.out.println("Error: Cannot divide by zero!");
                            valid = false;
                        } else {
                            result = num1 / num2;
                        }
                        break;
                    default:
                        System.out.println("Unknown operation.");
                        valid = false;
                        break;
                }

            if (valid) {
                System.out.println("Result: " + result);
            }
            break;

        }
        scanner.close();
    }


}
