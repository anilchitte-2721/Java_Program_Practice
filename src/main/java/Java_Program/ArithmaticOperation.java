package Java_Program;

import java.util.Scanner;

public class ArithmaticOperation {
    public static void main(String[] args) {
        int first, second, add, subtract, multiply;
        float divide;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number : ");
        first = sc.nextInt();

        System.out.println("Enter second number : ");
        second = sc.nextInt();

        add = first + second;
        subtract = first - second;
        multiply = first * second;
        divide = (float) first / second;

        System.out.println("Addition = " + add);
        System.out.println("Subtraction = " + subtract);
        System.out.println("Multiplication = " + multiply);
        System.out.println("Division = " + divide);


    }

}
