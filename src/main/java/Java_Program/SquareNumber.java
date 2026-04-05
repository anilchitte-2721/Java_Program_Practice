package Java_Program;

import java.util.Scanner;

public class SquareNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");

        int number = sc.nextInt();

        int square = number * number;
        System.out.println("Square of the given number : " + number + " is " + square);
        sc.close();

        
    }
}
