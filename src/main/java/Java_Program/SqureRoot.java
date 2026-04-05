package Java_Program;

import java.util.Scanner;

public class SqureRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find square root of the number : ");
        double number = sc.nextDouble();

        double result = Math.sqrt(number);

        System.out.println("Square root of the given " +number+ " is " + result);
        sc.close();

    }
}
