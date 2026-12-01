class Solution {
    public int lengthOfLastWord(String s) {
        
        int i=s.length()-1;
        while(i >= 0) {
            if(s.charAt(i) == ' ') {
                i--;
            } else {
                break;
            }
        }
        int len = 0;
        while(i >= 0) {
            if(s.charAt(i) == ' ') {
                break;
            }
            i--;
            len++;
        }
        return len;
    }
}