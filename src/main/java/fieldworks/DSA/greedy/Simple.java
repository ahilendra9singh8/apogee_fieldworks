package fieldworks.DSA.greedy;


import java.util.*;

class SolutionGreedy {

//    static class Item {
//        int value;
//        int weight;
//        double ratio;
//
//        Item(int value, int weight) {
//            this.value = value;
//            this.weight = weight;
//
//            this.ratio = (double) value / weight;
//        }
//    }
//
//    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
//        int n = val.length;
//        // Step 1: Create items
//        Item[] items = new Item[n];
//        for (int i = 0; i < n; i++) {
//            items[i] = new Item(val[i], wt[i]);
//        }
//        // Step 2: Sort by ratio (descending)
//        Arrays.sort(items, (a, b) ->
//                Double.compare(b.ratio, a.ratio)
//        );
//        // Step 3: Calculate maximum value
//        double totalValue = 0.0;
//        // Step 4: Traverse sorted items
//        for (int i = 0; i < n; i++) {
//            // Case 1: Complete item fits
//            if (items[i].weight <= capacity) {
//                totalValue += items[i].value;
//                capacity -= items[i].weight;
//            }
//            // Case 2: Only fraction fits
//            else {
//                double fraction = (double) capacity / items[i].weight;
//                totalValue += items[i].value * fraction;
//                // Bag is now full
//                break;
//            }
//        }
//        return totalValue;
//    }

//    public boolean canJump(int[] nums) {
//        int maxReach = 0;
//        for (int i = 0; i < nums.length; i++) {
//            if (i > maxReach) {
//                return false;
//            }
//            maxReach = Math.max(maxReach, i + nums[i]);
//            if (maxReach >= nums.length - 1) {
//                return true;
//            }
//        }
//        return true;
//    }

}


public class Simple {
    public static void main(String[] args) {
//        1. Assign Cookies: Greedy Algorithm and Solution
//        int[] g = {1, 2, 3};
//        int[] s = {1, 1};
//
//        Arrays.sort(g);
//        Arrays.sort(s);
//        int i = 0;
//        int j = 0;
//        int count = 0;
//        while (i < g.length && j < s.length) {
//            if (s[j] >= g[i]) {
//                count++;
//                i++;
//                j++;
//            } else {
//                j++;
//            }
//        }
//        System.out.println(count);

//        2.

//        int[] bills = {5, 5, 10, 10, 20};
//        boolean bool = true;
//        int five = 0;
//        int ten = 0;
//        for (int bill : bills) {
//            if (bill == 5) {
//                five++;
//            } else if (bill == 10) {
//                if (five >= 1) {
//                    five--;
//                    ten++;
//                } else {
//                    bool = false;
//                }
//            } else {
//                if (ten >= 1 && five >= 1) {
//                    ten--;
//                    five--;
//                } else if (five >= 3) {
//                    five -= 3;
//                } else {
//                    bool = false;
//                }
//            }
//        }
//        System.out.println(bool);

//        3.fractional Knapsack
//        int[] val = {60, 100, 120};
//        int[] wt = {10, 20, 30};
//        int capacity = 50;
//        SolutionGreedy sol = new SolutionGreedy();
//        double tottalValue = sol.fractionalKnapsack(val, wt,capacity);
//        System.out.println(tottalValue);
//
//        4.Jump Game I: Can You Reach the Last Index?
//        int[] nums = {2, 3, 1, 1, 4};
//        SolutionGreedy sol = new SolutionGreedy();
//        boolean result = sol.canJump(nums);
//        System.out.println(result);3

    }
}
