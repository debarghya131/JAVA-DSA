public class SegmentTreeProblems {
    // Build, query, update.
    public static class SegmentTree {
        private final int n;
        private final int[] tree;

        public SegmentTree(int[] arr) {
            n = arr.length;
            tree = new int[4 * n];
            build(arr, 1, 0, n - 1);
        }

        private void build(int[] arr, int node, int left, int right) {
            if (left == right) {
                tree[node] = arr[left];
                return;
            }
            int mid = left + (right - left) / 2;
            build(arr, node * 2, left, mid);
            build(arr, node * 2 + 1, mid + 1, right);
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }

        public int query(int ql, int qr) {
            return query(1, 0, n - 1, ql, qr);
        }

        private int query(int node, int left, int right, int ql, int qr) {
            if (qr < left || right < ql) return 0;
            if (ql <= left && right <= qr) return tree[node];
            int mid = left + (right - left) / 2;
            return query(node * 2, left, mid, ql, qr) + query(node * 2 + 1, mid + 1, right, ql, qr);
        }

        public void update(int index, int value) {
            update(1, 0, n - 1, index, value);
        }

        private void update(int node, int left, int right, int index, int value) {
            if (left == right) {
                tree[node] = value;
                return;
            }
            int mid = left + (right - left) / 2;
            if (index <= mid) update(node * 2, left, mid, index, value);
            else update(node * 2 + 1, mid + 1, right, index, value);
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }
    }

    public static class MinSegmentTree {
        private final int n;
        private final int[] tree;

        public MinSegmentTree(int[] arr) {
            n = arr.length;
            tree = new int[4 * n];
            build(arr, 1, 0, n - 1);
        }

        private void build(int[] arr, int node, int left, int right) {
            if (left == right) {
                tree[node] = arr[left];
                return;
            }
            int mid = left + (right - left) / 2;
            build(arr, node * 2, left, mid);
            build(arr, node * 2 + 1, mid + 1, right);
            tree[node] = Math.min(tree[node * 2], tree[node * 2 + 1]);
        }

        public int query(int ql, int qr) {
            return query(1, 0, n - 1, ql, qr);
        }

        private int query(int node, int left, int right, int ql, int qr) {
            if (qr < left || right < ql) return Integer.MAX_VALUE;
            if (ql <= left && right <= qr) return tree[node];
            int mid = left + (right - left) / 2;
            return Math.min(query(node * 2, left, mid, ql, qr), query(node * 2 + 1, mid + 1, right, ql, qr));
        }

        public void update(int index, int value) {
            update(1, 0, n - 1, index, value);
        }

        private void update(int node, int left, int right, int index, int value) {
            if (left == right) {
                tree[node] = value;
                return;
            }
            int mid = left + (right - left) / 2;
            if (index <= mid) update(node * 2, left, mid, index, value);
            else update(node * 2 + 1, mid + 1, right, index, value);
            tree[node] = Math.min(tree[node * 2], tree[node * 2 + 1]);
        }
    }
}
