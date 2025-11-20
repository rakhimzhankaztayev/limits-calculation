
import java.util.Scanner;

public class main {
    public static double inputApproachesX() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the value that x approaches (for example, 2):");
        while (!scanner.hasNextDouble()) {
            System.out.println("Please enter a number:");
            scanner.next();
        }
        double limitValue = scanner.nextDouble();
        System.out.printf("You entered x approaches: %.6f\n", limitValue);
        return limitValue;
    }

    public static String inputFunction() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the function in terms of x (for example: (x^2-4)/(x-2)):");        
        String function = scanner.nextLine();
        System.out.println("You entered function: " + function);
        return function;
    }
    
    public static String substituteXInFunction(String function, double x) {
        String substituted = function.replace("x", Double.toString(x));
        System.out.println("Function with x substituted: " + substituted);
        return substituted;
    }

    public static void finalCalculationOfLimit(String substituted){
        // This method just prints the substituted function.
        // Actual calculation is not implemented (no parser).
        System.out.println("Ready to calculate: " + substituted);
    }

    public static void main(String[] args) {
        String function = inputFunction();
        double x = inputApproachesX();
        String functionWithoutX = substituteXInFunction(function, x);
        finalCalculationOfLimit(functionWithoutX);
    }
}