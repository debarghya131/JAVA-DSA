import java.util.*;

public class PriorityQueueHeapProblems {
    // Min heap, max heap, heapify, k largest, kth largest.
    public static int kthLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int value : arr) {
            minHeap.offer(value);
            if (minHeap.size() > k) minHeap.poll();
        }
        return minHeap.peek();
    }

    public static void heapSort(int[] arr) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int value : arr) heap.offer(value);
        for (int i = 0; i < arr.length; i++) arr[i] = heap.poll();
    }

    public static List<Integer> topKFrequent(int[] arr, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int value : arr) freq.put(value, freq.getOrDefault(value, 0) + 1);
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

    public static int kthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int value : arr) {
            maxHeap.offer(value);
            if (maxHeap.size() > k) maxHeap.poll();
        }
        return maxHeap.peek();
    }

    public static int[] heapifyMax(int[] arr) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int value : arr) maxHeap.offer(value);
        for (int i = 0; i < arr.length; i++) arr[i] = maxHeap.poll();
        return arr;
    }
}
