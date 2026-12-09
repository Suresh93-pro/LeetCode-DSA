class Solution {
    public boolean isLongPressedName(String name, String typed) {

      int left = 0;
      int right = 0;

      while(left < name.length() && right < typed.length()) {
        if(name.charAt(left) == typed.charAt(right)) {
            left++;
            right++;
        }
        else  {
            if(right > 0 &&  typed.charAt(right) == typed.charAt(right-1)) {
            right++;
            }
        
            else {
                return false;
        }
      }
      }
      while(right < typed.length()) {
         if(right > 0 &&  typed.charAt(right) == typed.charAt(right-1)) {
            right++;
            }
        
            else {
                return false;
        }

      }
      return true;
    }
}