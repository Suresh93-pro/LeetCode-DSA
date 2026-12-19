
class Solution {
    public int getCommon(int[] nums1, int[] nums2) {

        int min1 = Integer.MAX_VALUE;

        int i = 0;
        int j = 0;

        while(i < nums1.length && j < nums2.length) {

            if(nums1[i] == nums2[j]) {
                min1 = nums1[i];
                break;
            }
            else if(nums1[i] < nums2[j]) {
                i++;
            }
            else {
                j++;
            }
        }

        if(min1 == Integer.MAX_VALUE) {
            return -1;
        }

        return min1;
    }
}
