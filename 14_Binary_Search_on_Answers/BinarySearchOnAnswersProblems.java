public class BinarySearchOnAnswersProblems {
    // Square root, allocate books, and other answer-space searches.
    public static int sqrtFloor(int n) {
        int left = 0, right = n, answer = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if ((long) mid * mid <= n) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return answer;
    }

    private static boolean canAllocate(int[] pages, int students, int limit) {
        int used = 1, current = 0;
        for (int pageCount : pages) {
            if (pageCount > limit) return false;
            if (current + pageCount > limit) {
                used++;
                current = pageCount;
            } else {
                current += pageCount;
            }
        }
        return used <= students;
    }

    public static int allocateBooks(int[] pages, int students) {
        if (students > pages.length) return -1;
        int left = 0, right = 0;
        for (int pageCount : pages) {
            left = Math.max(left, pageCount);
            right += pageCount;
        }
        int answer = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canAllocate(pages, students, mid)) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return answer;
    }

    public static int aggressiveCows(int[] stalls, int cows) {
        java.util.Arrays.sort(stalls);
        int left = 0, right = stalls[stalls.length - 1] - stalls[0], answer = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canPlace(stalls, cows, mid)) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return answer;
    }

    private static boolean canPlace(int[] stalls, int cows, int distance) {
        int placed = 1, last = stalls[0];
        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - last >= distance) {
                placed++;
                last = stalls[i];
            }
        }
        return placed >= cows;
    }
}
