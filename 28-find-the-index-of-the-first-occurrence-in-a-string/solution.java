class Solution {
    public int strStr(String haystack, String needle) {

        int left = 0;
        int right = 0;
        int min = 0;

        while(left <= haystack.length()-needle.length()) {
            right = 0;
            min = left;

            while(right < needle.length() && haystack.charAt(left+right)==needle.charAt(right)) {
                right++;
            }

            if(needle.length()==right) {
                return min;
            }

            left++;
        }

        return -1;
    }
}