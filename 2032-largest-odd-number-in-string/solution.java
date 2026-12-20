class Solution {
    public String largestOddNumber(String num) {

        int n = num.length()-1;

        while(n >= 0) {
            int last = num.charAt(n)-'0';

            if(last%2 != 0) {
                return num.substring(0,n+1);
            }

            n--;
        }

        return "";
    }
}