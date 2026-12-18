class Solution {
    public boolean find132pattern(int[] nums) {

        int left = 0;
        int middle =1;
        int right=2;

        while(right<nums.length) {

            if(nums[left] < nums[middle] && nums[middle] > nums[right]) {
                return true;
            }
            else {
                left++;
                middle++;
                right++;

            }
            
        }
        return false;
    }
}