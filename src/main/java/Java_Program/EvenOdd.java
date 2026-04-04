package Java_Program;

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to check : ");

        int n = sc.nextInt();


        if (n % 2 == 0)
            System.out.println("Given number is : " + n + " is positive");
        else
            System.out.println("Given number is : " + n + " is negative");

    }
}
