import java.util.Scanner;
import java.util.ArrayList;

public class NQueens {

    static int n;
    static int[][] board;
    static int count = 0;
    static ArrayList<int[][]> solutions = new ArrayList<int[][]>();

    static boolean issafe(int row, int col) {

        for (int i = 0; i < col; i++) {
            if (board[row][i] == 1) {
                return false;
            }
        }

        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        for (int i = row, j = col; i < n && j >= 0; i++, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    static void solve(int col) {

        if (col == n) {

            count++;

            int[][] temp = new int[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    temp[i][j] = board[i][j];
                }
            }

            solutions.add(temp);

            return;
        }

        for (int i = 0; i < n; i++) {

            if (issafe(i, col)) {

                board[i][col] = 1;

                solve(col + 1);

                board[i][col] = 0;
            }
        }
    }

    static void displaysolution(int index) {

        System.out.println("\nSolution " + (index + 1) + ":");

        int[][] temp = solutions.get(index);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (temp[i][j] == 1) {
                    System.out.print("Q ");
                } else {
                    System.out.print("- ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
    
        System.out.print("Enter number of queens: ");
        n = sc.nextInt();
    
        while (n <= 0) {
            System.out.println("Enter a positive number");
            System.out.print("Enter number of queens again: ");
            n = sc.nextInt();
        }
    
        board = new int[n][n];
    
        solve(0);
    
        System.out.println("\nTotal possible solutions: " + count);
    
        if (count == 0) {
            System.out.println("No possible solutions exist.");
            sc.close();
            return;
        }
    
        int displayed = 0;
    
        displaysolution(displayed);
        displayed++;
    
        while (displayed < count) {
    
            System.out.println("\nRemaining solutions: " + (count - displayed));
    
            System.out.print("Want more solutions? (yes/no): ");
            String choice = sc.next();
    
            while (!choice.equalsIgnoreCase("yes") &&
                   !choice.equalsIgnoreCase("no")) {
    
                System.out.print("Enter yes or no: ");
                choice = sc.next();
            }
    
            if (choice.equalsIgnoreCase("no")) {
                break;
            }
    
            int number;
    
            System.out.print("How many more solutions do you want? ");
            number = sc.nextInt();
    
            while (number <= 0 || number > count - displayed) {
                System.out.println("Enter a number between 1 and " + (count - displayed));
                System.out.print("Enter again: ");
                number = sc.nextInt();
            }
    
            for (int i = 0; i < number; i++) {
                displaysolution(displayed);
                displayed++;
            }
        }
    
        System.out.println("\nTotal solutions: " + count);
        System.out.println("Solutions displayed: " + displayed);
        System.out.println("Remaining solutions: " + (count - displayed));
        System.out.println("Program exited.");
    
        sc.close();
    }
}


/*

Input:-
Enter number of queens: 4


Output:-
Total possible solutions: 2
Solution 1:

0 1 0 0
0 0 0 1
1 0 0 0
0 0 1 0

Remaining solutions: 1
Want more solutions? (yes/no): yes
How many more solutions do you want? 5
.
.
.
.
.
Program exited.


*/