import java.util.Scanner;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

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

    public static void finalCalculatingLimit(String function, double x) {
        double h = 1e-6;
        try {
            Expression exprLeft = new ExpressionBuilder(function)
                .variable("x")
                .build()
                .setVariable("x", x - h);
            Expression exprRight = new ExpressionBuilder(function)
                .variable("x")
                .build()
                .setVariable("x", x + h);

            double left = exprLeft.evaluate();
            double right = exprRight.evaluate();
            double limit = (left + right) / 2;

            System.out.printf("Approximate limit of '%s' as x approaches %.6f is: %.6f\n", function, x, limit);
            System.out.println("======");
            System.out.println("Answer is:");
            System.out.println(limit);
            System.out.println("======");
        } catch (Exception e) {
            System.out.println("Could not evaluate limit for expression: " + function);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String function = inputFunction();
        double x = inputApproachesX();
        finalCalculatingLimit(function, x);
    }
}