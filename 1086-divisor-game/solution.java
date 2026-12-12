class Solution {
    public boolean divisorGame(int n) {
        for(int i = 2;i <1001; i++) {
            if(n % 2==0) {
                return true;
            }
        }
        return false;
        
    }
}