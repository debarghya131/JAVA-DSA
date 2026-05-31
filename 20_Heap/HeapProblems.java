import java.util.*;

public class HeapProblems {
    // Heap operations, top-k, merge k sorted arrays, median finder.
    public static class MedianFinder {
        private final PriorityQueue<Integer> left = new PriorityQueue<>(Comparator.reverseOrder());
        private final PriorityQueue<Integer> right = new PriorityQueue<>();

        public void addNum(int value) {
            if (left.isEmpty() || value <= left.peek()) left.offer(value);
            else right.offer(value);
            balance();
        }

        private void balance() {
            if (left.size() > right.size() + 1) right.offer(left.poll());
            else if (right.size() > left.size()) left.offer(right.poll());
        }

        public double findMedian() {
            if (left.size() == right.size()) return (left.peek() + right.peek()) / 2.0;
            return left.peek();
        }
    }

    public static List<Integer> mergeKSortedArrays(int[][] arrays) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) heap.offer(new int[] {arrays[i][0], i, 0});
        }
        List<Integer> result = new ArrayList<>();
        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            result.add(top[0]);
            int arrayIndex = top[1], elementIndex = top[2] + 1;
            if (elementIndex < arrays[arrayIndex].length) {
                heap.offer(new int[] {arrays[arrayIndex][elementIndex], arrayIndex, elementIndex});
            }
        }
        return result;
    }

    public static List<Integer> topKElements(int[] arr, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int value : arr) {
            heap.offer(value);
            if (heap.size() > k) heap.poll();
        }
        List<Integer> result = new ArrayList<>(heap);
        result.sort(Integer::compareTo);
        return result;
    }

    public static int kthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int value : arr) {
            maxHeap.offer(value);
            if (maxHeap.size() > k) maxHeap.poll();
        }
        return maxHeap.peek();
    }

    public static int[] buildMaxHeap(int[] arr) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int value : arr) heap.offer(value);
        for (int i = 0; i < arr.length; i++) arr[i] = heap.poll();
        return arr;
    }
}
