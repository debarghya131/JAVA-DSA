import java.util.*;

public class AdvancedTopicsProblems {
    // Bitmask DP, meet-in-the-middle, and other advanced patterns.
    public static boolean subsetSumMeetInTheMiddle(int[] arr, int target) {
        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);
        List<Integer> sumsLeft = allSubsetSums(left);
        Set<Integer> sumsRight = new HashSet<>(allSubsetSums(right));
        for (int sum : sumsLeft) if (sumsRight.contains(target - sum)) return true;
        return false;
    }

    private static List<Integer> allSubsetSums(int[] arr) {
        List<Integer> sums = new ArrayList<>();
        int total = 1 << arr.length;
        for (int mask = 0; mask < total; mask++) {
            int sum = 0;
            for (int bit = 0; bit < arr.length; bit++) if ((mask & (1 << bit)) != 0) sum += arr[bit];
            sums.add(sum);
        }
        return sums;
    }

    public static int tspMinCost(int[][] dist) {
        int n = dist.length;
        int[][] dp = new int[1 << n][n];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE / 4);
        dp[1][0] = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 || dp[mask][u] >= Integer.MAX_VALUE / 4) continue;
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0) continue;
                    int nextMask = mask | (1 << v);
                    dp[nextMask][v] = Math.min(dp[nextMask][v], dp[mask][u] + dist[u][v]);
                }
            }
        }
        int full = (1 << n) - 1;
        int best = Integer.MAX_VALUE / 4;
        for (int last = 0; last < n; last++) best = Math.min(best, dp[full][last] + dist[last][0]);
        return best;
    }

    public static int minimumSubsetDifference(int[] arr) {
        int total = 0;
        for (int value : arr) total += value;
        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int value : arr) {
            for (int sum = target; sum >= value; sum--) {
                dp[sum] |= dp[sum - value];
            }
        }
        for (int sum = target; sum >= 0; sum--) {
            if (dp[sum]) return total - 2 * sum;
        }
        return total;
    }
}
