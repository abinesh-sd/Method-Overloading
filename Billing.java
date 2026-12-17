
class Billing {

    static long toPaise(String rupees) {
        boolean negative = rupees.startsWith("-");
        if (negative) {
            rupees = rupees.substring(1);
        }

        String[] parts = rupees.split("\\.");
        long rupee = Long.parseLong(parts[0]);
        long paise = 0;

        if (parts.length > 1) {
            if (parts[1].length() > 2)
                throw new IllegalArgumentException("Invalid amount");

            paise = Long.parseLong(parts[1]);
            if (parts[1].length() == 1)
                paise *= 10;
        }

        long total = rupee * 100 + paise;
        return negative ? -total : total;
    }

    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    static String format(long paise) {
        return "Rs. " + (paise / 100) + "." +
                String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        long discount = applyDiscount(total, 12);
        long finalBill = addGst(discount, 18);

        System.out.println("Total: " + format(total));
        System.out.println("After Discount: " + format(discount));
        System.out.println("Final Bill: " + format(finalBill));
    }
}
