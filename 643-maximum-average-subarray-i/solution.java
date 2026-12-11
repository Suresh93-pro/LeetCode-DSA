class Solution {
    public double findMaxAverage(int[] nums, int k) {
          int sum = 0;
      
        for(int i = 0 ; i < k;i++) {
            sum = sum + nums[i];
            
        }
        int end = k;
        int next = end;
        double ave = (double) sum / k;
        double maxave = ave;
        for(int i = 1; i <= nums.length-k;i++) {
            sum = sum - nums[i-1] + nums[next];
            ave = (double) sum / k;
            next++;
        
        
        if(ave > maxave) {
            maxave = ave;
        }
        }
        return maxave;        
    }
}