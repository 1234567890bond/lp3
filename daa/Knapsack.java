import java.util.Scanner;

public class Knapsack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] profit = new int[n];
        int[] weight = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter profit of item " + (i + 1) + ": ");
            profit[i] = sc.nextInt();

            System.out.print("Enter weight of item " + (i + 1) + ": ");
            weight[i] = sc.nextInt();
        }

        System.out.print("Enter knapsack capacity: ");
        int w = sc.nextInt();

        int[][] dp = new int[n + 1][w + 1];

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= w; j++) {

                if (weight[i - 1] <= j) {

                    dp[i][j] = Math.max(
                        profit[i - 1] + dp[i - 1][j - weight[i - 1]],
                        dp[i - 1][j]
                    );

                } else {

                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        System.out.println("\nMaximum Profit: " + dp[n][w]);

        sc.close();
    }
}










/*

Input:-

Enter number of items: 4

Enter profit of item 1: 10
Enter weight of item 1: 1

Enter profit of item 2: 20
Enter weight of item 2: 2

Enter profit of item 3: 30
Enter weight of item 3: 3

Enter profit of item 4: 40
Enter weight of item 4: 4

Enter knapsack capacity: 5

Output:-

Maximum Profit: 50

*/