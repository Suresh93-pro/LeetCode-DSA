
class Solution {
    public int countDigitOne(int n) {

        if(n==0) {
            return 0;
        }

        long count = 0;

        for(long i = 1; i <= n; i = i * 10) {

            long last = (n / i) % 10;
            long right = n % i;
            long left = n / (i * 10);

            if(last == 0) {
                count += left * i;
            }
            else if(last == 1) {
                count += left * i + right + 1;
            }
            else {
                count += (left + 1) * i;
            }
        }

        return (int)count;
    }
}
