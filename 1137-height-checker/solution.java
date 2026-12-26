class Solution {
    public int heightChecker(int[] heights) {

        int[] exe = new int[heights.length];

        for(int i = 0; i<heights.length;i++) {
            exe[i]=heights[i];
        }
        Arrays.sort(exe);

        int count = 0;

        for(int i = 0; i<heights.length;i++) {
            if(heights[i]!=exe[i]) {
                count++;
            }
        }
        return count;
        
    }
}