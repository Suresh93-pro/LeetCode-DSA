class Solution {
    public int minimumRecolors(String blocks, int k) {
        int min = k;
        int left = 0;
        int count = 0;
        for(int right = 0; right < blocks.length();right++) {
            char ch = blocks.charAt(right);
            if(ch=='W') {
                count++;
            }
            if(right-left+1==k) {
                
                min = Math.min(min,count);
                char old = blocks.charAt(left);
                if(old=='W') {
                    count--;
                }
                left++;
            }
        }
        return min; 
    }
}