class Solution {
    public boolean containsDuplicate(int[] nums) {

        HashMap<Integer,Integer> map = new HashMap<>();


        for(int i = 0; i < nums.length;i++) {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        
             HashMap<Integer,Integer> seen = new HashMap<>();
        for(int i = 0; i< nums.length;i++) {

            seen.put(nums[i],seen.getOrDefault(nums[i],0)+1);

            if(map.get(nums[i]) > 1 && seen.get(nums[i])>=2) {
                return true;
            }
            


        }
        return false;
        
    }
}