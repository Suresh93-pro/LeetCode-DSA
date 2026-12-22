class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character,Integer> map = new HashMap<>();

        for(int i = 0; i<s.length();i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        
          int count = 0;
          ArrayList<Integer> list = new ArrayList<>(map.values());
          Collections.sort(list);
          for(int i= 0; i< list.size()-k;i++){
            count +=list.get(i);
          }
       
        return count;
        
    }
}