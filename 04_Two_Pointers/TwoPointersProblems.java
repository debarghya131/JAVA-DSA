public class TwoPointersProblems {
    // Opposite direction, same direction, pair sum, remove duplicates, container water.
    public static boolean pairSumSorted(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) return true;
            if (sum < target) left++;
            else right--;
        }
        return false;
    }

    public static int removeDuplicatesSorted(int[] arr) {
        if (arr.length == 0) return 0;
        int write = 1;
        for (int read = 1; read < arr.length; read++) {
            if (arr[read] != arr[write - 1]) arr[write++] = arr[read];
        }
        return write;
    }

    public static int maxWaterContainer(int[] heights) {
        int left = 0, right = heights.length - 1, best = 0;
        while (left < right) {
            int area = Math.min(heights[left], heights[right]) * (right - left);
            best = Math.max(best, area);
            if (heights[left] < heights[right]) left++;
            else right--;
        }
        return best;
    }

    public static boolean tripletSumSorted(int[] arr, int target) {
        for (int i = 0; i < arr.length - 2; i++) {
            int left = i + 1, right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == target) return true;
                if (sum < target) left++;
                else right--;
            }
        }
        return false;
    }

    public static int pairSumClosest(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int best = Integer.MAX_VALUE;
        while (left < right) {
            int sum = arr[left] + arr[right];
            best = Math.min(best, Math.abs(target - sum));
            if (sum < target) left++;
            else right--;
        }
        return best;
    }
}
