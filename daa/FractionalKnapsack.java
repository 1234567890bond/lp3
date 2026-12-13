import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

class Item {
    int profit, weight;
    double ratio;

    Item(int profit, int weight) {
        this.profit = profit;
        this.weight = weight;
        this.ratio = (double) profit / weight;
    }
}

public class FractionalKnapsack {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter profit of item " + (i + 1) + ": ");
            int profit = sc.nextInt();

            System.out.print("Enter weight of item " + (i + 1) + ": ");
            int weight = sc.nextInt();

            items[i] = new Item(profit, weight);
        }

        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        Arrays.sort(items, new Comparator<Item>() {
            public int compare(Item a, Item b) {
                return Double.compare(b.ratio, a.ratio);
            }
        });

        double totalprofit = 0;

        for (int i = 0; i < n; i++) {

            if (capacity == 0) {
                break;
            }

            if (items[i].weight <= capacity) {

                totalprofit += items[i].profit;
                capacity -= items[i].weight;

            } else {

                totalprofit += items[i].ratio * capacity;
                capacity = 0;
            }
        }

        System.out.println("\nMaximum Profit: " + totalprofit);

        sc.close();
    }
}

/*

Input:- 
Enter number of items: 3

Enter profit of item 1: 60
Enter weight of item 1: 10

Enter profit of item 2: 100
Enter weight of item 2: 20

Enter profit of item 3: 120
Enter weight of item 3: 30

Enter knapsack capacity: 50

Output: -
Maximum Profit: 240.0

*/