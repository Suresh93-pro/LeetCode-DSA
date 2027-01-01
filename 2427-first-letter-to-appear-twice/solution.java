class Solution {
    public char repeatedCharacter(String s) {

        HashMap<Character,Integer> map= new HashMap<>();

        for(int i = 0;i<s.length();i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        HashMap<Character,Integer> seen = new HashMap<>();
        for(int i = 0;i<s.length();i++) {
            seen.put(s.charAt(i),seen.getOrDefault(s.charAt(i),0)+1); 

            if(map.get(s.charAt(i))>1 && seen.get(s.charAt(i))==2) {
                return s.charAt(i);
            }
        }
        return 'a';



        
    }
}