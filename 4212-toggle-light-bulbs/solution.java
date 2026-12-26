class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> list = new ArrayList();

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<bulbs.size();i++) {
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
        }
        HashMap<Integer,Integer> seen = new HashMap<>();

        for(int i = 0; i<bulbs.size();i++) {
              seen.put(bulbs.get(i),seen.getOrDefault(bulbs.get(i),0)+1);

              if(map.get(bulbs.get(i))<=1 && seen.get(bulbs.get(i))==1) {
                list.add(bulbs.get(i));
              }          
        }
        Collections.sort(list);
        return list;  
    }
}