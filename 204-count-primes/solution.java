class Solution {
    public int countPrimes(int n) {

        int count = 0;
        if(n <=1) {
           count = 0;
        }
        for(int i = 2; i <=n;i++) {
            if(n%i==0) {
                continue;
            }
            else {
                count++;
            }
        }
        return count;
        
    }
}