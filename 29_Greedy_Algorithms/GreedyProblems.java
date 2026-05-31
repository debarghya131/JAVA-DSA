import java.util.*;

public class GreedyProblems {
    // Activity selection, fractional knapsack, minimum platforms style patterns.
    public static int activitySelection(int[] start, int[] end) {
        int n = start.length;
        int[][] acts = new int[n][2];
        for (int i = 0; i < n; i++) {
            acts[i][0] = start[i];
            acts[i][1] = end[i];
        }
        Arrays.sort(acts, Comparator.comparingInt(a -> a[1]));
        int count = 0, lastEnd = Integer.MIN_VALUE;
        for (int[] act : acts) {
            if (act[0] >= lastEnd) {
                count++;
                lastEnd = act[1];
            }
        }
        return count;
    }

    public static double fractionalKnapsack(int[] values, int[] weights, int capacity) {
        int n = values.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Double.compare((double) values[b] / weights[b], (double) values[a] / weights[a]));
        double total = 0.0;
        for (int index : order) {
            if (capacity == 0) break;
            int take = Math.min(capacity, weights[index]);
            total += take * ((double) values[index] / weights[index]);
            capacity -= take;
        }
        return total;
    }

    public static int jobSequencing(int[] deadlines, int[] profits) {
        int n = deadlines.length;
        int[][] jobs = new int[n][2];
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            jobs[i][0] = deadlines[i];
            jobs[i][1] = profits[i];
            maxDeadline = Math.max(maxDeadline, deadlines[i]);
        }
        Arrays.sort(jobs, (a, b) -> Integer.compare(b[1], a[1]));
        boolean[] slots = new boolean[maxDeadline + 1];
        int totalProfit = 0;
        for (int[] job : jobs) {
            for (int slot = job[0]; slot >= 1; slot--) {
                if (!slots[slot]) {
                    slots[slot] = true;
                    totalProfit += job[1];
                    break;
                }
            }
        }
        return totalProfit;
    }

    public static int minimumPlatforms(int[] arrival, int[] departure) {
        Arrays.sort(arrival);
        Arrays.sort(departure);
        int platforms = 0, best = 0, i = 0, j = 0;
        while (i < arrival.length && j < departure.length) {
            if (arrival[i] <= departure[j]) {
                platforms++;
                best = Math.max(best, platforms);
                i++;
            } else {
                platforms--;
                j++;
            }
        }
        return best;
    }
}
