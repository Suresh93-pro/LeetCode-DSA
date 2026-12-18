class Solution {
    public int maximumGap(int[] nums) {


    Arrays.sort(nums);
    int max = 0;
    int sum = 0;
    if(nums.length <=1) {
        return 0;
    }
    for(int i = 1; i < nums.length;i++) {
           
           sum = nums[i]-nums[i-1];

           max = Math.max(max,sum);

    }
    return max;
        
    }
}