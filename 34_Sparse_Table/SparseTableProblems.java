public class SparseTableProblems {
    // Range minimum query sparse table.
    public static class SparseTable {
        private final int[][] table;
        private final int[] log;

        public SparseTable(int[] arr) {
            int n = arr.length;
            log = new int[n + 1];
            for (int i = 2; i <= n; i++) log[i] = log[i / 2] + 1;
            int levels = log[n] + 1;
            table = new int[levels][n];
            System.arraycopy(arr, 0, table[0], 0, n);
            for (int level = 1; level < levels; level++) {
                int len = 1 << level;
                for (int i = 0; i + len <= n; i++) {
                    table[level][i] = Math.min(table[level - 1][i], table[level - 1][i + (len >> 1)]);
                }
            }
        }

        public int queryMin(int left, int right) {
            int len = right - left + 1;
            int level = log[len];
            return Math.min(table[level][left], table[level][right - (1 << level) + 1]);
        }
    }

    public static class MaxSparseTable {
        private final int[][] table;
        private final int[] log;

        public MaxSparseTable(int[] arr) {
            int n = arr.length;
            log = new int[n + 1];
            for (int i = 2; i <= n; i++) log[i] = log[i / 2] + 1;
            int levels = log[n] + 1;
            table = new int[levels][n];
            System.arraycopy(arr, 0, table[0], 0, n);
            for (int level = 1; level < levels; level++) {
                int len = 1 << level;
                for (int i = 0; i + len <= n; i++) {
                    table[level][i] = Math.max(table[level - 1][i], table[level - 1][i + (len >> 1)]);
                }
            }
        }

        public int queryMax(int left, int right) {
            int len = right - left + 1;
            int level = log[len];
            return Math.max(table[level][left], table[level][right - (1 << level) + 1]);
        }
    }
}
