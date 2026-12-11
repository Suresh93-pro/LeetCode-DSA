class Solution {
    public int divide(int dividend, int divisor) {

        long a = dividend;
        long b = divisor;
        long quotient = 0;

        boolean negative = (a < 0) ^ (b < 0);

        if (a < 0) {
            a = -a;
        }

        if (b < 0) {
            b = -b;
        }

        while (a >= b) {
    long temp = b;
    long count = 1;

    while (a >= (temp << 1)) {
        temp = temp << 1;
        count = count << 1;
    }

    a = a - temp;
    quotient = quotient + count;
}

        if (negative) {
            quotient = -quotient;
        }

        if (quotient > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }

        if (quotient < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }

        return (int) quotient;
    }
}
