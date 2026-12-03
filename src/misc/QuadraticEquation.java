package misc;

import java.util.Scanner;

/*
 * Quadratic Equation Solver
 * Reads a, b and c for ax^2 + bx + c = 0 and uses the discriminant
 * D = b^2 - 4ac to print two real roots, one repeated root or two complex roots.
 * If a = 0 it solves the linear equation bx + c = 0 instead.
 *
 * Input : a = 1, b = -3, c = 2   ->  Output: x1 = 2.00, x2 = 1.00
 * Input : a = 1, b = 2,  c = 5   ->  Output: x1 = -1.00 + 2.00i, x2 = -1.00 - 2.00i
 */
public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the value of a: ");
        double a = in.nextDouble();
        System.out.print("Enter the value of b: ");
        double b = in.nextDouble();
        System.out.print("Enter the value of c: ");
        double c = in.nextDouble();

        if (a == 0) {
            // Not quadratic -> linear equation: bx + c = 0
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Infinite solutions (every x works).");
                } else {
                    System.out.println("No solution.");
                }
            } else {
                double x = -c / b + 0.0;   // + 0.0 turns -0.0 into 0.0
                System.out.printf("Not quadratic. Linear root: x = %.2f%n", x);
            }
            in.close();
            return;
        }

        // Discriminant: D = b^2 - 4ac
        double discriminant = Math.pow(b, 2) - 4 * a * c;

        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Two real roots:");
            System.out.printf("x1 = %.2f, x2 = %.2f%n", root1, root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a) + 0.0;   // + 0.0 avoids printing -0.00
            System.out.println("One repeated root:");
            System.out.printf("x = %.2f%n", root);
        } else {
            double realPart = -b / (2 * a) + 0.0;
            double imagPart = Math.abs(Math.sqrt(Math.abs(discriminant)) / (2 * a));
            System.out.println("Two complex roots:");
            System.out.printf("x1 = %.2f + %.2fi%n", realPart, imagPart);
            System.out.printf("x2 = %.2f - %.2fi%n", realPart, imagPart);
        }

        in.close();
    }
}