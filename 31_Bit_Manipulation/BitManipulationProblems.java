public class BitManipulationProblems {
    // AND, OR, XOR, shifts, set/clear/toggle, count set bits.
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static int setBit(int n, int bit) {
        return n | (1 << bit);
    }

    public static int clearBit(int n, int bit) {
        return n & ~(1 << bit);
    }

    public static int toggleBit(int n, int bit) {
        return n ^ (1 << bit);
    }

    public static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    public static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    public static int lowestSetBit(int n) {
        return n & -n;
    }

    public static int[] swapUsingXor(int a, int b) {
        a ^= b;
        b ^= a;
        a ^= b;
        return new int[] {a, b};
    }
}
