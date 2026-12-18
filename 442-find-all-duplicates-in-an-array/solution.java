class Solution {
    public List<Integer> findDuplicates(int[] nums) {

        List<Integer> list = new ArrayList();

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<nums.length;i++) {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        HashMap<Integer,Integer> seen = new HashMap<>();
        for(int i = 0; i < nums.length;i++) {
               seen.put(nums[i],seen.getOrDefault(nums[i],0)+1);

               if(map.get(nums[i])>1 && seen.get(nums[i])==2) {
                list.add(nums[i]);
               }
        }
        return list;
        
    }
}