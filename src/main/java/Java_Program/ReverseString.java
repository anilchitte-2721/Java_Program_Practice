package Java_Program;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
//        String original = "Anil Chitte";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your string you want to reverse : ");
        String original = sc.nextLine();
//        String reversed = new StringBuilder(original).reverse().toString();

        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }

        System.out.println("Original string is :" + original);
        System.out.println("Reversed string is :" + reversed);

    }
}
