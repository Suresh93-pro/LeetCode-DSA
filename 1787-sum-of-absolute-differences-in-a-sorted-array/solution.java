class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {

        List<Integer> list = new ArrayList<>();

        int n = nums.length;
        long total = 0;

        for(int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        long prefix = 0;

        for(int i = 0; i < nums.length; i++) {
            long sum = 0;

            long left = (long)nums[i] * i - prefix;

            long right = total - prefix - nums[i]
                         - (long)nums[i] * (n-i-1);

            sum = left + right;

            list.add((int)sum);

            prefix += nums[i];
        }

        int[] result = new int[list.size()];

        for(int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}