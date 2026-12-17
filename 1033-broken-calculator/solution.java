class Solution {
    public int brokenCalc(int startValue, int target) {

        int count = 0;
        while(startValue < target) {
            count++;
            if(target % 2 > 0) {
                target++;
            }
            else {
                target = target / 2;
            }
        }
        return count+(startValue-target);
        
    }
}