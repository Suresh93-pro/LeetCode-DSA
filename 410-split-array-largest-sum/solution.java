class Solution {
    public int splitArray(int[] nums, int k) {

        int sum = 0;
        int n = nums.length;
        int max = 0;

        for(int i = 0; i < n; i++) {
            sum += nums[i];
            max = Math.max(max, nums[i]);
        }

        int left = max;
        int right = sum;

        while(left < right) {
            int mid = (left + right) / 2;
            int count = 1;
            int temp = 0;

            for(int i = 0; i < n; i++) {
                if(temp + nums[i] > mid) {
                    count++;
                    temp = nums[i];
                }
                else {
                    temp += nums[i];
                }
            }

            if(count <= k) {
                right = mid;
            }
            else {
                left = mid + 1;
            }
        }

        return left;
    }
}