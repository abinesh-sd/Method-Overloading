
class SafeMath {

    static long add(int a, int b) {
        long result = (long) a + b;
        return result;
    }

    static long multiply(int a, int b) {
        long result = (long) a * b;
        return result;
    }

    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException("Byte overflow detected");
        }
        return (byte) value;
    }

    public static void main(String[] args) {

        System.out.println("Addition: " +
                add(Integer.MAX_VALUE, 1));

        System.out.println("Multiplication: " +
                multiply(100000, 100000));

        try {
            System.out.println("Byte: " + toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
