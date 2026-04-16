import java.util.Arrays;

public class Knapsack {

    public static void main(String[] args) {

        int[] profit = {60, 100, 120};
        int[] weight = {10, 20, 30};
        int capacity = 50;

        int n = profit.length;

        // Calculate ratio (profit/weight)
        double[] ratio = new double[n];
        Integer[] index = new Integer[n];

        for (int i = 0; i < n; i++) {
            ratio[i] = (double) profit[i] / weight[i];
            index[i] = i;
        }

        // Sort indices based on ratio (descending)
        Arrays.sort(index, (a, b) -> Double.compare(ratio[b], ratio[a]));

        double maxProfit = 0.0;

        for (int i = 0; i < n; i++) {
            int idx = index[i];

            if (capacity >= weight[idx]) {
                // take full item
                capacity -= weight[idx];
                maxProfit += profit[idx];
            } else {
                // take fractional part
                maxProfit += profit[idx] * ((double) capacity / weight[idx]);
                break;
            }
        }

        System.out.println("Maximum Profit = " + maxProfit);
    }
}