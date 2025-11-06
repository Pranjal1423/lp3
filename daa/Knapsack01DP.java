import java.util.*;

public class Knapsack01DP {

    static int knapsack(int[] values, int[] weights, int capacity, int n) {
        int[][] dp = new int[n + 1][capacity + 1];

        // Build DP table bottom-up
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        values[i - 1] + dp[i - 1][w - weights[i - 1]],
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // // Print which items were included
        // int res = dp[n][capacity];
        // int w = capacity;
        // System.out.println("\nItems included in the knapsack:");
        // for (int i = n; i > 0 && res > 0; i--) {
        //     if (res == dp[i - 1][w]) continue; // item not included
        //     else {
        //         System.out.println("Item " + i + " (Value: " + values[i - 1] + ", Weight: " + weights[i - 1] + ")");
        //         res -= values[i - 1];
        //         w -= weights[i - 1];
        //     }
        // }

        return dp[n][capacity];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] values = new int[n];
        int[] weights = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter value and weight of item " + (i + 1) + ": ");
            values[i] = sc.nextInt();
            weights[i] = sc.nextInt();
        }

        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        int maxValue = knapsack(values, weights, capacity, n);

        System.out.println("\nMaximum value in Knapsack = " + maxValue);

        sc.close();
    }
}





// Enter number of items: 4
// Enter value and weight of item 1: 3 2
// Enter value and weight of item 2: 7 2
// Enter value and weight of item 3: 2 4
// Enter value and weight of item 4: 9 5
// Enter knapsack capacity: 10

// Maximum value in Knapsack = 19



// Given Data
// Item	Value	Weight
// 1	3	2
// 2	7	2
// 3	2	4
// 4	9	5
// Knapsack Capacity (W)	10	

// Number of items n = 4



// 🧱 Initialization

// dp[0][w] = 0 → 0 items → profit = 0

// dp[i][0] = 0 → 0 capacity → profit = 0

// So the first row and first column are all 0.

// 🧮 DP Table Construction

// We’ll fill for i = 1 to 4 and w = 0 to 10.

// Item 1: value = 3, weight = 2
// Capacity (w)	0	1	2	3	4	5	6	7	8	9	10
// dp[1][w]	0	0	3	3	3	3	3	3	3	3	3

// 📝 Explanation:
// For capacity ≥ 2, we can include item 1 → profit = 3.

// Item 2: value = 7, weight = 2

// Now we decide for each capacity whether to include or skip item 2.

// Capacity (w)	0	1	2	3	4	5	6	7	8	9	10
// dp[2][w]	0	0	7	7	10	10	10	10	10	10	10

// 📝 Explanation:

// For w=2 → max(7, 0) = 7 (include item 2)

// For w=4 → we can include both item 1 and 2 (3+7=10)

// Item 3: value = 2, weight = 4
// Capacity (w)	0	1	2	3	4	5	6	7	8	9	10
// dp[3][w]	0	0	7	7	10	10	10	12	12	12	12

// 📝 Explanation:

// For small capacities (<4), can’t take it.

// For w=7 → can take item 3 (weight 4) + item 2 (weight 2) = total 6 weight → 7+2=9 (but 12 from earlier items is greater)
// → So we keep max(10, 12) = 12
// (Basically, item 3 doesn’t help much because its value is small)

// Item 4: value = 9, weight = 5
// Capacity (w)	0	1	2	3	4	5	6	7	8	9	10
// dp[4][w]	0	0	7	7	10	10	16	16	19	19	19

// 📝 Explanation:

// For w=5 → max(skip=10, take=9) = 10

// For w=6 → include item 4 (9) + best from remaining 1 capacity → 9+7=16

// For w=8–10 → maximum = 19 (items 1 + 2 + 4)

// ✅ Final DP Table
// i\w	0	1	2	3	4	5	6	7	8	9	10
// 0	0	0	0	0	0	0	0	0	0	0	0
// 1	0	0	3	3	3	3	3	3	3	3	3
// 2	0	0	7	7	10	10	10	10	10	10	10
// 3	0	0	7	7	10	10	10	12	12	12	12
// 4	0	0	7	7	10	10	16	16	19	19	19
// 🏁 Final Answer

// Maximum Profit = 19

// Items included: 1, 2, and 4
// (Total weight = 2 + 2 + 5 = 9 ≤ 10)
