class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int max = 0;
        int left=0;
        for(int right = 0;right < s.length();right++) {
            char ch = s.charAt(right);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
                count++;
            }
            if(right-left+1==k) {
                max = Math.max(max,count);
                char old=s.charAt(left);
                if(old =='a' || old =='e' || old =='i' || old =='o' || old =='u') {
                    count--;
                }
                left++;
            }
        }
        return max;
        
    }
}