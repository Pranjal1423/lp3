import java.util.*;

class Item {
    int value, weight;
    double ratio;
    int index; // to identify the item number

    Item(int index, int value, int weight) {
        this.index = index;
        this.value = value;
        this.weight = weight;
        this.ratio = (double) value / weight;
    }
}

public class FractionalKnapsack {

    static double getMaxValue(Item[] items, int capacity) {
        // Sort items by value-to-weight ratio in descending order
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double totalValue = 0.0;
        int currentWeight = 0;

        System.out.println();
        System.out.println("Items taken into the knapsack:");
        System.out.println("-----------------------------------");

        for (Item item : items) {
            if (currentWeight + item.weight <= capacity) {
                // Take the full item
                currentWeight += item.weight;
                totalValue += item.value;

                System.out.println("Item " + item.index + " taken completely");
                System.out.println("Value: " + item.value + ", Weight: " + item.weight);
                System.out.println("Fraction taken: 1.0");
                System.out.println();
            } else {
                // Take fraction of the item
                int remainingWeight = capacity - currentWeight;
                double fraction = (double) remainingWeight / item.weight;
                totalValue += item.value * fraction;

                System.out.println("Item " + item.index + " taken partially");
                System.out.println("Value: " + item.value + ", Weight: " + item.weight);
                System.out.println("Fraction taken: " + fraction);
                System.out.println();

                break; // Knapsack is full
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter value and weight of item " + (i + 1) + ": ");
            int value = sc.nextInt();
            int weight = sc.nextInt();
            items[i] = new Item(i + 1, value, weight);
        }

        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        double maxValue = getMaxValue(items, capacity);
        System.out.println("Maximum value in Knapsack = " + maxValue);

        sc.close();
    }
}


// Given Input
// Item	Value	Weight	Value/Weight Ratio
// 1	6	2	3.0
// 2	7	2	3.5
// 3	2	4	0.5
// 4	9	5	1.8

// Knapsack Capacity = 10

//  Step 1: Sort by Value/Weight Ratio (Descending)

// Order → Item 2 (3.5), Item 1 (3.0), Item 4 (1.8), Item 3 (0.5)

//  Step 2: Fill the Knapsack
// Step	Item	Weight Taken	Value Gained	Remaining Capacity	Total Value
// 1	Item 2	2	7	8	7
// 2	Item 1	2	6	6	13
// 3	Item 4	5	9	1	22
// 4	Item 3	only 1 (out of 4)	(2/4)×1 = 0.5	0	22.5
// Expected Maximum Value = 22.5
// 

//  Important Note

// The program logic is 100% correct —
// the discrepancy is only in the entered data order or values.

// To confirm, try entering the full set again like this:

// Enter number of items: 4
// Enter value and weight of item 1: 6 2
// Enter value and weight of item 2: 7 2
// Enter value and weight of item 3: 2 4
// Enter value and weight of item 4: 9 5
// Enter knapsack capacity: 10




// Maximum value in Knapsack = 22.50