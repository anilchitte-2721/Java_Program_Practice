package Java_Program;

public class PrintNumbers {
    public static void main(String[] args) {
        System.out.println("Program by using for loop");

//        By using for loop
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        System.out.println("=======================================");
        System.out.println("Program by using while loop");

//        By Using While loop
        int i = 1;
        while (i <= 10) {
            System.out.println(i);
            i++;
        }
        System.out.println("=======================================");
        System.out.println("Program by using do-while loop");
        int n = 1;
        do {
            System.out.println(n);
            n++;
        } while (n <= 10);
    }
}
