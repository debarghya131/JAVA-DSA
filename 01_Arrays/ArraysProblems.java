import java.util.*;

public class ArraysProblems {
    // Array basics, traversal, min/max, Kadane, rotation, majority element.
    public static int maxElement(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int value : arr) max = Math.max(max, value);
        return max;
    }

    public static int minElement(int[] arr) {
        int min = Integer.MAX_VALUE;
        for (int value : arr) min = Math.min(min, value);
        return min;
    }

    public static int kadane(int[] arr) {
        int best = arr[0], current = arr[0];
        for (int i = 1; i < arr.length; i++) {
            current = Math.max(arr[i], current + arr[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public static void rotateRightByOne(int[] arr) {
        if (arr.length <= 1) return;
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) arr[i] = arr[i - 1];
        arr[0] = last;
    }

    public static int majorityElement(int[] arr) {
        int candidate = 0, count = 0;
        for (int value : arr) {
            if (count == 0) candidate = value;
            count += (value == candidate) ? 1 : -1;
        }
        return candidate;
    }

    public static int[] prefixSum(int[] arr) {
        int[] prefix = new int[arr.length];
        if (arr.length == 0) return prefix;
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) prefix[i] = prefix[i - 1] + arr[i];
        return prefix;
    }

    public static void rotateLeftByK(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return;
        k %= n;
        if (k < 0) k += n;
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }

    public static int missingNumber(int[] arr, int n) {
        long expected = (long) n * (n + 1) / 2;
        long actual = 0;
        for (int value : arr) actual += value;
        return (int) (expected - actual);
    }

    public static int secondLargest(int[] arr) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value > first) {
                second = first;
                first = value;
            } else if (value > second && value != first) {
                second = value;
            }
        }
        return second;
    }

    public static void moveZeroes(int[] arr) {
        int write = 0;
        for (int value : arr) if (value != 0) arr[write++] = value;
        while (write < arr.length) arr[write++] = 0;
    }

    public static void dutchNationalFlag(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                swap(arr, low++, mid++);
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                swap(arr, mid, high--);
            }
        }
    }

    public static int[][] mergeIntervals(int[][] intervals) {
        if (intervals.length == 0) return intervals;
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();
        int[] current = Arrays.copyOf(intervals[0], 2);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) current[1] = Math.max(current[1], intervals[i][1]);
            else {
                merged.add(current);
                current = Arrays.copyOf(intervals[i], 2);
            }
        }
        merged.add(current);
        return merged.toArray(new int[merged.size()][]);
    }

    private static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left++] = arr[right];
            arr[right--] = temp;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
