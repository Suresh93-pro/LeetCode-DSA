class Solution {
  public int[] arrayRankTransform(int[] arr) {
    int[] copy = new int[arr.length];
    for(int i = 0; i < arr.length; i++) {
      copy[i] = arr[i];
    }
    Arrays.sort(copy);
    
    Map<Integer, Integer> map = new HashMap();
    for(int i = 0; i < copy.length; i++) {
      map.putIfAbsent(copy[i], map.size() + 1);
    }
    
    int[] res = new int[arr.length];
    for(int i = 0; i < arr.length; i++) {
      res[i] = map.get(arr[i]);
    }
    return res;
  }
}