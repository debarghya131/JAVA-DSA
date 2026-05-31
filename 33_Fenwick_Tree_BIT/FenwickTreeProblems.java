public class FenwickTreeProblems {
    // Prefix sum and update.
    public static class Fenwick {
        private final int[] bit;

        public Fenwick(int size) {
            bit = new int[size + 1];
        }

        public void add(int index, int delta) {
            for (int i = index + 1; i < bit.length; i += i & -i) bit[i] += delta;
        }

        public int sum(int index) {
            int total = 0;
            for (int i = index + 1; i > 0; i -= i & -i) total += bit[i];
            return total;
        }

        public int rangeSum(int left, int right) {
            return sum(right) - (left == 0 ? 0 : sum(left - 1));
        }

        public int lowerBoundPrefix(int target) {
            int idx = 0, bitMask = Integer.highestOneBit(bit.length - 1);
            for (int step = bitMask; step != 0; step >>= 1) {
                int next = idx + step;
                if (next < bit.length && bit[next] < target) {
                    target -= bit[next];
                    idx = next;
                }
            }
            return idx;
        }
    }
}
