class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        int n = s.length();
        int temp = n;

        StringBuilder str = new StringBuilder();
        
        for(int i =0; i<words.length;i++) {
            String word = words[i];

            int len = word.length();

            if(temp>=len) {
                str.append(word);
                temp -= len;
            }
            else {
                break;
            }

        }
        return s.equals(str.toString());
    }
}