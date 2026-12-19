import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        int fact = 1;
        Scanner scanner = new Scanner(System.in);
        Factorial factorial = new Factorial();
        System.out.println("factorial: " + factorial);
        System.out.println("scanner: " + scanner);
        System.out.printf("Enter a number: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.printf("%d! = %d", n, fact);
        // System.out.println(n + "! = " + fact);

        scanner.close();
    }
}