class Solution {
    public boolean checkInclusion(String s1, String s2) {
        


        int k = s1.length();
        if(k>s2.length()) {
            return false;
        }
        int[] arr1 = new int[26];
        int[] arr2 = new int[26];

        for(int i = 0; i < k;i++){
            arr1[s1.charAt(i)-'a']++;
            arr2[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(arr1,arr2)) {
            return true;
        }
        for(int right = k; right < s2.length();right++) {

            arr2[s2.charAt(right)-'a']++;
            arr2[s2.charAt(right-k)-'a']--;
            if(Arrays.equals(arr1,arr2)){
                return true;
            }
        }
        return false;
    }
}