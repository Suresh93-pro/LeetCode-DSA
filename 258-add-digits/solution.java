
class Solution {
    public int addDigits(int num) {

        int sum = 0;
        int finalsum = 0;

        while (num > 0) {
            int lastdigit = num % 10;
            sum = sum + lastdigit;
            num = num / 10;
        }

        while (sum > 9) {
            finalsum = 0;
            int temp = sum;

            while (temp > 0) {
                int finaldigit = temp % 10;
                finalsum = finalsum + finaldigit;
                temp = temp / 10;
            }

            sum = finalsum;
        }

        return sum;
    }
}
