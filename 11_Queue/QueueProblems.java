import java.util.*;

public class QueueProblems {
    // Queue operations, circular queue, queue using stacks.
    public static class CircularQueue {
        private final int[] data;
        private int front = 0;
        private int size = 0;

        public CircularQueue(int capacity) {
            data = new int[capacity];
        }

        public boolean offer(int value) {
            if (size == data.length) return false;
            data[(front + size) % data.length] = value;
            size++;
            return true;
        }

        public int poll() {
            if (size == 0) throw new NoSuchElementException();
            int value = data[front];
            front = (front + 1) % data.length;
            size--;
            return value;
        }
    }

    public static class QueueUsingStacks {
        private final Deque<Integer> input = new ArrayDeque<>();
        private final Deque<Integer> output = new ArrayDeque<>();

        public void offer(int value) {
            input.push(value);
        }

        public int poll() {
            move();
            return output.pop();
        }

        public int peek() {
            move();
            return output.peek();
        }

        private void move() {
            if (output.isEmpty()) while (!input.isEmpty()) output.push(input.pop());
        }
    }

    public static class StackUsingQueues {
        private Queue<Integer> primary = new ArrayDeque<>();
        private Queue<Integer> secondary = new ArrayDeque<>();

        public void push(int value) {
            secondary.offer(value);
            while (!primary.isEmpty()) secondary.offer(primary.poll());
            Queue<Integer> temp = primary;
            primary = secondary;
            secondary = temp;
        }

        public int pop() {
            return primary.poll();
        }

        public int peek() {
            return primary.peek();
        }
    }

    public static void reverseQueue(Queue<Integer> queue) {
        Deque<Integer> stack = new ArrayDeque<>();
        while (!queue.isEmpty()) stack.push(queue.poll());
        while (!stack.isEmpty()) queue.offer(stack.pop());
    }
}
