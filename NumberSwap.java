
class NumberSwap {
    static void swap(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("a = " + a + ", b = " + b);
    }
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n = n & (n - 1);
            count++;
        }
        return count;
    }
    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }
    static int multiplyBy8(int n) {
        return n << 3;
    }
    static int divideBy4(int n) {
        return n >> 2;
    }
    public static void main(String[] args) {
        swap(10, 20);
        int[] values = {8, 16, 7, 4, 10};
        for (int n : values) {
            System.out.println("Number: " + n);
            System.out.println("Power of Two: " + isPowerOfTwo(n));
            System.out.println("Set Bits: " + countSetBits(n));
            System.out.println("Odd: " + isOdd(n));
            System.out.println("Multiply by 8: " + multiplyBy8(n));
            System.out.println("Divide by 4: " + divideBy4(n));
        }
        int n = -16;
        System.out.println("Negative Number: " + n);
        System.out.println("Using >> : " + (n >> 2));
        System.out.println("Using >>> : " + (n >>> 2));
    }
}
