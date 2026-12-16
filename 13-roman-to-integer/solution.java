class Solution {
    public int romanToInt(String s) {
        int sum = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int val = 0;

            if(ch == 'I') {
                val = 1;
            }
            else if(ch == 'V') {
                val = 5;
            }
            else if(ch == 'X') {
                val = 10;
            }
            else if(ch == 'L') {
                val = 50;
            }
            else if(ch == 'C') {
                val = 100;
            }
            else if(ch == 'D') {
                val = 500;
            }
            else if(ch == 'M') {
                val = 1000;
            }

            if(i + 1 < s.length() && val < romanValue(s.charAt(i + 1))) {
                sum = sum - val;
            }
            else {
                sum = sum + val;
            }
        }

        return sum;
    }

    public int romanValue(char ch) {
        if(ch == 'I') return 1;
        else if(ch == 'V') return 5;
        else if(ch == 'X') return 10;
        else if(ch == 'L') return 50;
        else if(ch == 'C') return 100;
        else if(ch == 'D') return 500;
        else return 1000;
    }
}
