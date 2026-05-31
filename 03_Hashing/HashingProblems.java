import java.util.*;

public class HashingProblems {
    // HashMap, HashSet, prefix sums, and duplicate detection.
    public static boolean containsDuplicate(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        for (int value : arr) {
            if (!seen.add(value)) return true;
        }
        return false;
    }

    public static Map<Integer, Integer> frequencyMap(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int value : arr) map.put(value, map.getOrDefault(value, 0) + 1);
        return map;
    }

    public static int subarraySum(int[] arr, int target) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int prefix = 0, answer = 0;
        for (int value : arr) {
            prefix += value;
            answer += prefixCount.getOrDefault(prefix - target, 0);
            prefixCount.put(prefix, prefixCount.getOrDefault(prefix, 0) + 1);
        }
        return answer;
    }

    public static int countDistinct(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int value : arr) set.add(value);
        return set.size();
    }

    public static int firstNonRepeatingChar(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : s.toCharArray()) freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        for (int i = 0; i < s.length(); i++) {
            if (freq.get(s.charAt(i)) == 1) return i;
        }
        return -1;
    }

    public static int[] frequencyArray(int[] arr, int maxValue) {
        int[] freq = new int[maxValue + 1];
        for (int value : arr) {
            if (0 <= value && value <= maxValue) freq[value]++;
        }
        return freq;
    }

    public static int[] twoSumIndices(int[] arr, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (seen.containsKey(complement)) return new int[] {seen.get(complement), i};
            seen.put(arr[i], i);
        }
        return new int[] {-1, -1};
    }

    public static int longestConsecutiveSequence(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int value : arr) set.add(value);
        int best = 0;
        for (int value : set) {
            if (!set.contains(value - 1)) {
                int current = value;
                int length = 1;
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }

    public static List<Integer> topKFrequent(int[] arr, int k) {
        Map<Integer, Integer> freq = frequencyMap(arr);
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            heap.offer(new int[] {entry.getKey(), entry.getValue()});
            if (heap.size() > k) heap.poll();
        }
        List<Integer> result = new ArrayList<>();
        while (!heap.isEmpty()) result.add(heap.poll()[0]);
        Collections.reverse(result);
        return result;
    }

    public static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
}
