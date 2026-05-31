import java.util.*;

public class RecursionProblems {
    // Base case, recursive calls, tail recursion style utilities.
    public static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static long power(long base, int exp) {
        if (exp == 0) return 1;
        long half = power(base, exp / 2);
        long squared = half * half;
        return (exp % 2 == 0) ? squared : squared * base;
    }

    public static List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();
        buildSubsets(arr, 0, new ArrayList<>(), result);
        return result;
    }

    private static void buildSubsets(int[] arr, int index, List<Integer> current, List<List<Integer>> result) {
        if (index == arr.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        buildSubsets(arr, index + 1, current, result);
        current.add(arr[index]);
        buildSubsets(arr, index + 1, current, result);
        current.remove(current.size() - 1);
    }

    public static int fibonacciRecursive(int n) {
        if (n <= 1) return n;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static int sumOfDigits(int n) {
        if (n < 10) return n;
        return n % 10 + sumOfDigits(n / 10);
    }

    public static String reverseStringRec(String s) {
        if (s.length() <= 1) return s;
        return reverseStringRec(s.substring(1)) + s.charAt(0);
    }
}
