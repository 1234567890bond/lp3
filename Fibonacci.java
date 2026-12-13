import java.util.Scanner;

public class Fibonacci {

    static int recursive(int n) {
        if (n <= 1) {
            return n;
        }
        return recursive(n - 1) + recursive(n - 2);
    }

    static void nonrecursive(int n) {
        int a = 0, b = 1, c;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        System.out.println("\nNon-Recursive Fibonacci:");
        nonrecursive(n);

        System.out.println("\nRecursive Fibonacci:");

        for (int i = 0; i < n; i++) {
            System.out.print(recursive(i) + " ");
        }

        sc.close();
    }
}


/*

Enter number of terms: 7

Non-Recursive Fibonacci:
0 1 1 2 3 5 8

Recursive Fibonacci:
0 1 1 2 3 5 8

*/