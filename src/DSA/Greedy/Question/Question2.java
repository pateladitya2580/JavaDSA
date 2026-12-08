package DSA.Greedy.Question;
/*
Fractional Knapsack Problem

Problem Statement:
Given the weights and profits of N items, in the form of {profit, weight},
put these items in a knapsack of capacity W to get the maximum total profit
in the knapsack. In Fractional Knapsack, we can break items for maximizing
the total value of the knapsack.

Example 1:
Input: arr[] = {{60, 10}, {100, 20}, {120, 30}}, W = 50
Output: 240
Explanation: By taking items of weight 10 and 20 kg and 2/3 fraction of
30 kg.
Hence total price will be 60 + 100 + (2/3)*(120) = 240

Example 2:
Input: arr[] = {{500, 30}}, W = 10
Output: 166.667
 */
import java.util.Arrays;
public class Question2 {
    public static double getMaxValue(itemValue[] arr, int capacity) {

        // Sort according to profit/weight ratio
        Arrays.sort(arr);

        double totalProfit = 0;

        for (itemValue item : arr) {

            if (item.weight <= capacity) {

                totalProfit += item.profit;
                capacity -= item.weight;

            } else {

                double fraction = (double) capacity / item.weight;

                totalProfit += item.profit * fraction;

                break;
            }
        }

        return totalProfit;
    }

    // Implement Comparable
    public static class itemValue implements Comparable<itemValue> {

        int profit, weight;

        itemValue(int profit, int weight) {
            this.profit = profit;
            this.weight = weight;
        }
        public int compareTo(itemValue other) {

            double r1 = (double) this.profit / this.weight;
            double r2 = (double) other.profit / other.weight;

            // Descending order of ratio
            return Double.compare(r2, r1);
        }
    }

    public static void main(String[] args) {

        itemValue[] arr = {
                new itemValue(60, 10),
                new itemValue(100, 20),
                new itemValue(120, 30)
        };

        System.out.println(getMaxValue(arr, 50));
    }
}
/*
## Comparable – Direct Subtraction vs compare()

### 1. Direct Subtraction (-)

Jab integer values compare karni ho, tab use kar sakte hain.

Example: Student ke Roll Number ko sort karna.

```java
public int compareTo(Student s) {
    return this.rno - s.rno;
}
```

- `this.rno` = Current object ka roll number.
- `s.rno` = Dusre object ka roll number.


### 2. Double.compare()

Jab decimal values (`double`) compare karni ho, tab use karte hain.

Example: Student ki percentage ke basis par sorting.

```java
public int compareTo(Student s) {
    return Double.compare(this.percentage, s.percentage);
}
```

Example:

```java
this.percentage = 89.5;
s.percentage = 78.1;

return Double.compare(89.5, 78.1);

 */
//===========================================================================
/*

1. Create itemValue class.
2. Implement Comparable<itemValue>.
3. Override compareTo() to compare profit/weight ratios.
4. Sort array using Arrays.sort(arr).
5. Initialize totalProfit = 0.
6. Traverse sorted array.
7. If complete item fits:
      Add complete profit.
      Reduce capacity.
8. Otherwise:
      Calculate fraction.
      Add fractional profit.
      Break loop.
9. Return totalProfit.

 */