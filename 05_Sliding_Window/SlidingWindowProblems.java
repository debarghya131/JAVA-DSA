import java.util.*;

public class SlidingWindowProblems {
    // Fixed and variable window, max sum subarray, longest unique substring.
    public static int maxSumFixedWindow(int[] arr, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) sum += arr[i];
        int best = sum;
        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i - k];
            best = Math.max(best, sum);
        }
        return best;
    }

    public static int longestSubstringWithoutRepeating(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastSeen.containsKey(ch)) left = Math.max(left, lastSeen.get(ch) + 1);
            lastSeen.put(ch, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static int minLengthSubarraySumAtLeastTarget(int[] arr, int target) {
        int left = 0, sum = 0, best = Integer.MAX_VALUE;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= arr[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static int longestSubstringWithKDistinct(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            freq.put(s.charAt(right), freq.getOrDefault(s.charAt(right), 0) + 1);
            while (freq.size() > k) {
                char ch = s.charAt(left++);
                int count = freq.get(ch) - 1;
                if (count == 0) freq.remove(ch);
                else freq.put(ch, count);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static List<Integer> firstNegativeInWindow(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        Deque<Integer> negatives = new ArrayDeque<>();
        for (int right = 0; right < arr.length; right++) {
            if (arr[right] < 0) negatives.offer(right);
            if (right >= k - 1) {
                while (!negatives.isEmpty() && negatives.peek() < right - k + 1) negatives.poll();
                result.add(negatives.isEmpty() ? 0 : arr[negatives.peek()]);
            }
        }
        return result;
    }

    public static int countAnagrams(String text, String pattern) {
        if (pattern.length() > text.length()) return 0;
        int[] need = new int[256];
        int[] window = new int[256];
        for (char ch : pattern.toCharArray()) need[ch]++;
        int matches = 0;
        for (int right = 0; right < text.length(); right++) {
            window[text.charAt(right)]++;
            if (right >= pattern.length()) window[text.charAt(right - pattern.length())]--;
            if (right >= pattern.length() - 1 && Arrays.equals(need, window)) matches++;
        }
        return matches;
    }

    public static int maxConsecutiveOnesWithKFlips(int[] arr, int k) {
        int left = 0, zeros = 0, best = 0;
        for (int right = 0; right < arr.length; right++) {
            if (arr[right] == 0) zeros++;
            while (zeros > k) {
                if (arr[left++] == 0) zeros--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
