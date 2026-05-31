import java.util.*;

public class StringAlgorithmsProblems {
    // KMP, Z algorithm, Rabin-Karp style string matching helpers.
    public static List<Integer> kmpSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        if (pattern.isEmpty()) return matches;
        int[] lps = buildLps(pattern);
        int i = 0, j = 0;
        while (i < text.length()) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
                if (j == pattern.length()) {
                    matches.add(i - j);
                    j = lps[j - 1];
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return matches;
    }

    private static int[] buildLps(String pattern) {
        int[] lps = new int[pattern.length()];
        for (int i = 1, len = 0; i < pattern.length();) {
            if (pattern.charAt(i) == pattern.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return lps;
    }

    public static int[] zAlgorithm(String s) {
        int n = s.length();
        int[] z = new int[n];
        for (int left = 0, right = 0, i = 1; i < n; i++) {
            if (i <= right) z[i] = Math.min(right - i + 1, z[i - left]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }
        return z;
    }

    public static List<Integer> rabinKarpSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        if (pattern.isEmpty() || pattern.length() > text.length()) return matches;
        long base = 256;
        long mod = 1_000_000_007L;
        long patternHash = 0, windowHash = 0, power = 1;
        for (int i = 0; i < pattern.length() - 1; i++) power = (power * base) % mod;
        for (int i = 0; i < pattern.length(); i++) {
            patternHash = (patternHash * base + pattern.charAt(i)) % mod;
            windowHash = (windowHash * base + text.charAt(i)) % mod;
        }
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            if (patternHash == windowHash && text.startsWith(pattern, i)) matches.add(i);
            if (i < text.length() - pattern.length()) {
                windowHash = (windowHash - text.charAt(i) * power) % mod;
                if (windowHash < 0) windowHash += mod;
                windowHash = (windowHash * base + text.charAt(i + pattern.length())) % mod;
            }
        }
        return matches;
    }

    public static int manacherLongestPalindromeLength(String s) {
        String transformed = "^";
        for (char ch : s.toCharArray()) transformed += "#" + ch;
        transformed += "#$";
        int[] p = new int[transformed.length()];
        int center = 0, right = 0, best = 0;
        for (int i = 1; i < transformed.length() - 1; i++) {
            int mirror = 2 * center - i;
            if (i < right) p[i] = Math.min(right - i, p[mirror]);
            while (transformed.charAt(i + 1 + p[i]) == transformed.charAt(i - 1 - p[i])) p[i]++;
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
            best = Math.max(best, p[i]);
        }
        return best;
    }
}
